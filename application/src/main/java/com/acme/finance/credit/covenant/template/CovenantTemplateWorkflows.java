package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantTemplateWorkflows {
    private CovenantTemplateWorkflows() {}

    public static CovenantTemplateWorkflow newCovenantTemplateWorkflow(CovenantTemplateStore store, Clock clock, Registry flags) {
        return new CovenantTemplateWorkflow(
                store,
                CovenantTemplateRules.defaultCovenantTemplateValidator(),
                clock,
                new ArrayList<>(),
                CovenantTemplateEngines.defaultCovenantTemplateEngine(flags));
    }
}
