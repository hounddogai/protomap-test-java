package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackDriverDigestWorkflows {
    private FallbackDriverDigestWorkflows() {}

    public static FallbackDriverDigestManager newFallbackDriverDigestManager(FallbackDriverDigestStore store, Clock clock) {
        return new FallbackDriverDigestManager(
                store,
                FallbackDriverDigestRules.defaultFallbackDriverDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
