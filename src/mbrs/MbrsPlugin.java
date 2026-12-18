package mbrs;

import com.nomagic.actions.NMAction;
import com.nomagic.magicdraw.actions.ActionsConfiguratorsManager;
import mbrs.generator.GeneratorRegistry;
import mbrs.generator.GeneratorSettings;

import java.io.File;

public class MbrsPlugin extends com.nomagic.magicdraw.plugins.Plugin {
    public static final GeneratorSettings SETTINGS = new GeneratorSettings();

    @Override
    public void init() {
        String templateRoot = getDescriptor().getPluginDirectory().getPath() + File.separator + "templates";
        GeneratorRegistry.configure(SETTINGS, templateRoot);
        ActionsConfiguratorsManager.getInstance().addMainMenuConfigurator(
                new MainMenuConfigurator(new NMAction[]{new GenerateAction("Generate .NET Application")}));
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
