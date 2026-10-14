package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PolicyBreachTemplateWorkflows {
    private PolicyBreachTemplateWorkflows() {}

    public static PolicyBreachTemplateManager newPolicyBreachTemplateManager(PolicyBreachTemplateStore store, Clock clock, Registry flags) {
        return new PolicyBreachTemplateManager(
                store,
                PolicyBreachTemplateRules.defaultPolicyBreachTemplateValidator(),
                clock,
                new ArrayList<>(),
                PolicyBreachTemplateEngines.defaultPolicyBreachTemplateEngine(flags));
    }
}
