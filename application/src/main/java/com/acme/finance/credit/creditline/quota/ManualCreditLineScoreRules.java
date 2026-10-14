package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public final class ManualCreditLineScoreRules {
    private ManualCreditLineScoreRules() {}

    public static ManualCreditLineScoreValidator defaultManualCreditLineScoreValidator() {
        return new ManualCreditLineScoreValidator(
                new ArrayList<>(List.of(
                        new ManualCreditLineScoreAmountRangeRule(1.3, 1538.8),
                        new ManualCreditLineScoreAttemptsRangeRule(120, 120),
                        new ManualCreditLineScoreApprovalLimitRangeRule(9.1, 794.0))));
    }
}
