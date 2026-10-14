package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalHeadcountPlanItemWorkflows {
    private RegionalHeadcountPlanItemWorkflows() {}

    public static RegionalHeadcountPlanItemWorkflow newRegionalHeadcountPlanItemWorkflow(RegionalHeadcountPlanItemStore store, Clock clock, Registry flags) {
        return new RegionalHeadcountPlanItemWorkflow(
                store,
                RegionalHeadcountPlanItemRules.defaultRegionalHeadcountPlanItemValidator(),
                clock,
                new ArrayList<>(),
                RegionalHeadcountPlanItemEngines.defaultRegionalHeadcountPlanItemEngine(flags));
    }
}
