package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceBundleWorkflows {
    private VarianceBundleWorkflows() {}

    public static VarianceBundleManager newVarianceBundleManager(VarianceBundleStore store, Clock clock, Registry flags) {
        return new VarianceBundleManager(
                store,
                VarianceBundleRules.defaultVarianceBundleValidator(),
                clock,
                new ArrayList<>(),
                VarianceBundleEngines.defaultVarianceBundleEngine(flags));
    }
}
