package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanManifestWorkflows {
    private HeadcountPlanManifestWorkflows() {}

    public static HeadcountPlanManifestWorkflow newHeadcountPlanManifestWorkflow(HeadcountPlanManifestStore store, Clock clock, Registry flags) {
        return new HeadcountPlanManifestWorkflow(
                store,
                HeadcountPlanManifestRules.defaultHeadcountPlanManifestValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanManifestEngines.defaultHeadcountPlanManifestEngine(flags));
    }
}
