package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackSpendLimitBundleWorkflows {
    private FallbackSpendLimitBundleWorkflows() {}

    public static FallbackSpendLimitBundleManager newFallbackSpendLimitBundleManager(FallbackSpendLimitBundleStore store, Clock clock) {
        return new FallbackSpendLimitBundleManager(
                store,
                FallbackSpendLimitBundleRules.defaultFallbackSpendLimitBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
