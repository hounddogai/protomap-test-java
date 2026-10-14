package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplatePlanWorkflows {
    private TemplatePlanWorkflows() {}

    public static TemplatePlanService newTemplatePlanService(TemplatePlanStore store, Clock clock, Registry flags) {
        return new TemplatePlanService(
                store,
                TemplatePlanRules.defaultTemplatePlanValidator(),
                clock,
                new ArrayList<>(),
                TemplatePlanEngines.defaultTemplatePlanEngine(flags));
    }
}
