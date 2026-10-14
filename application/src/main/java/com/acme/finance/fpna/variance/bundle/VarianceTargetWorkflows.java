package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceTargetWorkflows {
    private VarianceTargetWorkflows() {}

    public static VarianceTargetManager newVarianceTargetManager(VarianceTargetStore store, Clock clock) {
        return new VarianceTargetManager(
                store,
                VarianceTargetRules.defaultVarianceTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
