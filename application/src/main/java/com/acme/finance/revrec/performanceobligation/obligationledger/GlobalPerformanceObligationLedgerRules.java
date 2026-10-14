package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationLedgerRules {
    private GlobalPerformanceObligationLedgerRules() {}

    public static GlobalPerformanceObligationLedgerValidator defaultGlobalPerformanceObligationLedgerValidator() {
        return new GlobalPerformanceObligationLedgerValidator(
                new ArrayList<>(List.of(
                        new GlobalPerformanceObligationLedgerRequiredTitleRule(
                                "global performance obligation ledger needs an entry"),
                        new GlobalPerformanceObligationLedgerSourceLengthRule(120),
                        new GlobalPerformanceObligationLedgerMarginRangeRule(1.4, 2183.6))));
    }
}
