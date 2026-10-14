package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingCashPositionBundleWorkflows {
    private PendingCashPositionBundleWorkflows() {}

    public static PendingCashPositionBundleDesk newPendingCashPositionBundleDesk(PendingCashPositionBundleStore store, Clock clock) {
        return new PendingCashPositionBundleDesk(
                store,
                PendingCashPositionBundleRules.defaultPendingCashPositionBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
