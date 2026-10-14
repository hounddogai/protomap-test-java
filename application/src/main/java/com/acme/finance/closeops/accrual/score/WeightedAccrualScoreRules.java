package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAccrualScoreRules {
    private WeightedAccrualScoreRules() {}

    public static WeightedAccrualScoreValidator defaultWeightedAccrualScoreValidator() {
        return new WeightedAccrualScoreValidator(
                new ArrayList<>(List.of(
                        new WeightedAccrualScoreCodePrefixRule("Q"),
                        new WeightedAccrualScoreActiveGuardRule(255),
                        new WeightedAccrualScoreNameLengthRule(255))));
    }
}
