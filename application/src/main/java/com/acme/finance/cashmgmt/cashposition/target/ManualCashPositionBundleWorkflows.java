package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualCashPositionBundleWorkflows {
    private ManualCashPositionBundleWorkflows() {}

    public static ManualCashPositionBundleManager newManualCashPositionBundleManager(ManualCashPositionBundleStore store, Clock clock) {
        return new ManualCashPositionBundleManager(
                store,
                ManualCashPositionBundleRules.defaultManualCashPositionBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
