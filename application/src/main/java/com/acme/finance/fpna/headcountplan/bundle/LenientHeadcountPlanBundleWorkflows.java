package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientHeadcountPlanBundleWorkflows {
    private LenientHeadcountPlanBundleWorkflows() {}

    public static LenientHeadcountPlanBundleCoordinator newLenientHeadcountPlanBundleCoordinator(LenientHeadcountPlanBundleStore store, Clock clock, Registry flags) {
        return new LenientHeadcountPlanBundleCoordinator(
                store,
                LenientHeadcountPlanBundleRules.defaultLenientHeadcountPlanBundleValidator(),
                clock,
                new ArrayList<>(),
                LenientHeadcountPlanBundleEngines.defaultLenientHeadcountPlanBundleEngine(flags));
    }
}
