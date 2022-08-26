// License: GPL. For details, see LICENSE file.
package org.openstreetmap.josm.actions;

import static org.openstreetmap.josm.tools.I18n.tr;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

import org.openstreetmap.josm.command.ChangePropertyCommand;
import org.openstreetmap.josm.command.Command;
import org.openstreetmap.josm.command.SequenceCommand;
import org.openstreetmap.josm.data.osm.DataSet;
import org.openstreetmap.josm.data.osm.Way;
import org.openstreetmap.josm.tools.Shortcut;

import javax.swing.JOptionPane;

import org.openstreetmap.josm.gui.Notification;

/**
 * This action displays set a custom tag in ways
 */


public final class UpdateTagActionTag extends JosmAction {

    /**
     * Constructs a new {@code AddNodeAction}.
     */

    public UpdateTagActionTag() {
        super(tr("project"), "project", tr(""),
                Shortcut.registerShortcut("project:indigo_phase2_2022_assig04", tr("Edit: {0}", tr("Add tag project")),
                        KeyEvent.VK_1, Shortcut.SHIFT), true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isEnabled()) {
            return;
        }

        //=========================================================== start
        //Get source layer
        DataSet set = getLayerManager().getActiveDataSet();
        Collection<Way> selection = set == null ? Collections.<Way>emptySet() : set.getSelectedWays();
        if (selection.isEmpty()) {
            return;
        }

        //Set commands for updating
        Collection<Command> commands = new ArrayList<>();
        // set comands
        commands.add(new ChangePropertyCommand(selection, "project", "indigo_phase2_2022_assig04"));
        commands.add(new ChangePropertyCommand(selection, "farm", "yes"));

        SequenceCommand sequenceCommand = new SequenceCommand("change values", commands);
        sequenceCommand.executeCommand();
        new Notification(tr("farm : yes")).setIcon(JOptionPane.INFORMATION_MESSAGE).setDuration(Notification.TIME_SHORT).show();
    }

    @Override
    protected boolean listenToSelectionChange() {
        return false;
    }

    @Override
    protected void updateEnabledState() {
        setEnabled(getLayerManager().getEditLayer() != null);
    }
}
