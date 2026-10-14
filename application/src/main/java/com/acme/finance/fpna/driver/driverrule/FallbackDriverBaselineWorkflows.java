package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackDriverBaselineWorkflows {
    private FallbackDriverBaselineWorkflows() {}

    public static FallbackDriverBaselineService newFallbackDriverBaselineService(FallbackDriverBaselineStore store, Clock clock) {
        return new FallbackDriverBaselineService(
                store,
                FallbackDriverBaselineRules.defaultFallbackDriverBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
