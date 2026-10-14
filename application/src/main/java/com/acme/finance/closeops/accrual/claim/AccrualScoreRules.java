package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public final class AccrualScoreRules {
    private AccrualScoreRules() {}

    public static AccrualScoreValidator defaultAccrualScoreValidator() {
        return new AccrualScoreValidator(
                new ArrayList<>(List.of(
                        new AccrualScoreCodeLengthRule(120),
                        new AccrualScoreScoreRangeRule(9.8, 1945.4),
                        new AccrualScoreCodePrefixRule("ACM"))));
    }
}
