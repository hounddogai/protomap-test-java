package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyVarianceProfileWorkflows {
    private LegacyVarianceProfileWorkflows() {}

    public static LegacyVarianceProfileWorkflow newLegacyVarianceProfileWorkflow(LegacyVarianceProfileStore store, Clock clock) {
        return new LegacyVarianceProfileWorkflow(
                store,
                LegacyVarianceProfileRules.defaultLegacyVarianceProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
