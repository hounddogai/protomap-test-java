package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionBundleWorkflows {
    private CashPositionBundleWorkflows() {}

    public static CashPositionBundleManager newCashPositionBundleManager(CashPositionBundleStore store, Clock clock) {
        return new CashPositionBundleManager(
                store,
                CashPositionBundleRules.defaultCashPositionBundleValidator(),
                clock,
                new ArrayList<>(),
                CashPositionBundleEngines.defaultCashPositionBundleEngine());
    }
}
