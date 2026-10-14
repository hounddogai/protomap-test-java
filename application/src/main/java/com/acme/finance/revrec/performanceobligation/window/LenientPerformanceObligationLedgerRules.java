package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public final class LenientPerformanceObligationLedgerRules {
    private LenientPerformanceObligationLedgerRules() {}

    public static LenientPerformanceObligationLedgerValidator defaultLenientPerformanceObligationLedgerValidator() {
        return new LenientPerformanceObligationLedgerValidator(
                new ArrayList<>(List.of(
                        new LenientPerformanceObligationLedgerScoreRangeRule(7.5, 3283.8),
                        new LenientPerformanceObligationLedgerCodePrefixRule("OPS"),
                        new LenientPerformanceObligationLedgerRequiredSourceRule(
                                "lenient performance obligation ledger needs this field"),
                        new LenientPerformanceObligationLedgerRequiredLabelRule(
                                "lenient performance obligation ledger needs an entry"),
                        new LenientPerformanceObligationLedgerLabelLengthRule(1000),
                        new LenientPerformanceObligationLedgerAmountRangeRule(3.0, 3154.3))));
    }
}
