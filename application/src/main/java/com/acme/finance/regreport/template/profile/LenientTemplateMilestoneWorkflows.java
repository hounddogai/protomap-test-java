package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientTemplateMilestoneWorkflows {
    private LenientTemplateMilestoneWorkflows() {}

    public static LenientTemplateMilestoneCoordinator newLenientTemplateMilestoneCoordinator(LenientTemplateMilestoneStore store, Clock clock) {
        return new LenientTemplateMilestoneCoordinator(
                store,
                LenientTemplateMilestoneRules.defaultLenientTemplateMilestoneValidator(),
                clock,
                new ArrayList<>(),
                LenientTemplateMilestoneEngines.defaultLenientTemplateMilestoneEngine());
    }
}
