package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateMilestoneWorkflows {
    private TemplateMilestoneWorkflows() {}

    public static TemplateMilestoneDesk newTemplateMilestoneDesk(TemplateMilestoneStore store, Clock clock) {
        return new TemplateMilestoneDesk(
                store,
                TemplateMilestoneRules.defaultTemplateMilestoneValidator(),
                clock,
                new ArrayList<>(),
                TemplateMilestoneEngines.defaultTemplateMilestoneEngine());
    }
}
