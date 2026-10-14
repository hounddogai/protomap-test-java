package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyVarianceTargetWorkflows {
    private LegacyVarianceTargetWorkflows() {}

    public static LegacyVarianceTargetDesk newLegacyVarianceTargetDesk(LegacyVarianceTargetStore store, Clock clock, Registry flags) {
        return new LegacyVarianceTargetDesk(
                store,
                LegacyVarianceTargetRules.defaultLegacyVarianceTargetValidator(),
                clock,
                new ArrayList<>(),
                LegacyVarianceTargetEngines.defaultLegacyVarianceTargetEngine(flags));
    }
}
