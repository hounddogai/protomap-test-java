package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionScoreRules {
    private CashPositionScoreRules() {}

    public static CashPositionScoreValidator defaultCashPositionScoreValidator() {
        return new CashPositionScoreValidator(
                new ArrayList<>(List.of(
                        new CashPositionScorePrincipalRangeRule(9.5, 1121.5),
                        new CashPositionScoreUnitLengthRule(16),
                        new CashPositionScoreFxRateRangeRule(2.8, 780.4),
                        new CashPositionScoreLabelLengthRule(16))));
    }
}
