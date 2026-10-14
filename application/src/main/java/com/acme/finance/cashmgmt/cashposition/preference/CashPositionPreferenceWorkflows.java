package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionPreferenceWorkflows {
    private CashPositionPreferenceWorkflows() {}

    public static CashPositionPreferenceCoordinator newCashPositionPreferenceCoordinator(CashPositionPreferenceStore store, Clock clock) {
        return new CashPositionPreferenceCoordinator(
                store,
                CashPositionPreferenceRules.defaultCashPositionPreferenceValidator(),
                clock,
                new ArrayList<>(),
                CashPositionPreferenceEngines.defaultCashPositionPreferenceEngine());
    }
}
