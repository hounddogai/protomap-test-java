package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionScoreRules {
    private LenientCashPositionScoreRules() {}

    public static LenientCashPositionScoreValidator defaultLenientCashPositionScoreValidator() {
        return new LenientCashPositionScoreValidator(
                new ArrayList<>(List.of(
                        new LenientCashPositionScoreInterestRateRangeRule(4.7, 4225.4),
                        new LenientCashPositionScoreRateRangeRule(9.5, 4568.3),
                        new LenientCashPositionScoreCodePrefixRule("REF"),
                        new LenientCashPositionScoreGraceDaysRangeRule(80, 120))));
    }
}
