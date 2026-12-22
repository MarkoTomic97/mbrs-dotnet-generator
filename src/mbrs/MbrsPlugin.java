package mbrs;

import com.nomagic.actions.NMAction;
import com.nomagic.magicdraw.actions.ActionsConfiguratorsManager;
import com.nomagic.magicdraw.actions.MDAction;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;

public class MbrsPlugin extends com.nomagic.magicdraw.plugins.Plugin {

    @Override
    public void init() {
        MDAction generatePlaceholder = new MDAction(
                "", "Generate .NET Application", null, null) {
            @Override
            public void actionPerformed(ActionEvent event) {
                JOptionPane.showMessageDialog(null,
                        "MBRS .NET Generator is loaded. " +
                                "Generation will be implemented in the next steps.");
            }
        };

        ActionsConfiguratorsManager.getInstance().addMainMenuConfigurator(
                new MainMenuConfigurator(new NMAction[]{generatePlaceholder}));
    }

    @Override
    public boolean close() {
        return true;
    }

    @Override
    public boolean isSupported() {
        return true;
    }
}