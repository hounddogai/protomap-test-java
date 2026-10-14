package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackWithholdingDigestWorkflows {
    private FallbackWithholdingDigestWorkflows() {}

    public static FallbackWithholdingDigestManager newFallbackWithholdingDigestManager(FallbackWithholdingDigestStore store, Clock clock) {
        return new FallbackWithholdingDigestManager(
                store,
                FallbackWithholdingDigestRules.defaultFallbackWithholdingDigestValidator(),
                clock,
                new ArrayList<>(),
                FallbackWithholdingDigestEngines.defaultFallbackWithholdingDigestEngine());
    }
}
