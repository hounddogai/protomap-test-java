package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalHeadcountPlanManifestWorkflows {
    private RegionalHeadcountPlanManifestWorkflows() {}

    public static RegionalHeadcountPlanManifestService newRegionalHeadcountPlanManifestService(RegionalHeadcountPlanManifestStore store, Clock clock) {
        return new RegionalHeadcountPlanManifestService(
                store,
                RegionalHeadcountPlanManifestRules.defaultRegionalHeadcountPlanManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
