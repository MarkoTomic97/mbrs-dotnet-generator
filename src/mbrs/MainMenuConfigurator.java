package mbrs;

import com.nomagic.actions.AMConfigurator;
import com.nomagic.actions.ActionsCategory;
import com.nomagic.actions.ActionsManager;
import com.nomagic.actions.NMAction;
import com.nomagic.magicdraw.actions.MDActionsCategory;

public class MainMenuConfigurator implements AMConfigurator {
    private final NMAction[] actions;

    public MainMenuConfigurator(NMAction[] actions) {
        this.actions = actions;
    }

    @Override
    public void configure(ActionsManager manager) {
        ActionsCategory category = (ActionsCategory) manager.getActionFor("Code Generation");
        if (category == null) {
            category = new MDActionsCategory("Code Generation", "Code Generation");
            category.setNested(true);
            manager.addCategory(category);
        }
        for (NMAction action : actions) category.addAction(action);
    }

    @Override
    public int getPriority() {
        return AMConfigurator.MEDIUM_PRIORITY;
    }
}
