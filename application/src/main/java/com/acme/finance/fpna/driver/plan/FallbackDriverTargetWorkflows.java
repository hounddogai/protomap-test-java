package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackDriverTargetWorkflows {
    private FallbackDriverTargetWorkflows() {}

    public static FallbackDriverTargetDesk newFallbackDriverTargetDesk(FallbackDriverTargetStore store, Clock clock) {
        return new FallbackDriverTargetDesk(
                store,
                FallbackDriverTargetRules.defaultFallbackDriverTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
