package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCashPositionSnapshotRules {
    private GlobalCashPositionSnapshotRules() {}

    public static GlobalCashPositionSnapshotValidator defaultGlobalCashPositionSnapshotValidator() {
        return new GlobalCashPositionSnapshotValidator(
                new ArrayList<>(List.of(
                        new GlobalCashPositionSnapshotScoreRangeRule(1.9, 1802.2),
                        new GlobalCashPositionSnapshotCodePrefixRule("Q"),
                        new GlobalCashPositionSnapshotCounterpartyLengthRule(255),
                        new GlobalCashPositionSnapshotAllowedCounterpartyRule(
                                new ArrayList<>(List.of("regional", "pending", "primary"))))));
    }
}
