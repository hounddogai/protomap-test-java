package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingHeadcountPlanTemplateWorkflows {
    private RollingHeadcountPlanTemplateWorkflows() {}

    public static RollingHeadcountPlanTemplateService newRollingHeadcountPlanTemplateService(RollingHeadcountPlanTemplateStore store, Clock clock) {
        return new RollingHeadcountPlanTemplateService(
                store,
                RollingHeadcountPlanTemplateRules.defaultRollingHeadcountPlanTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
