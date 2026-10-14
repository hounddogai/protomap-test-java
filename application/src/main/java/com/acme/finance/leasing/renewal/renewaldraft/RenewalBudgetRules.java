package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public final class RenewalBudgetRules {
    private RenewalBudgetRules() {}

    public static RenewalBudgetValidator defaultRenewalBudgetValidator() {
        return new RenewalBudgetValidator(
                new ArrayList<>(List.of(
                        new RenewalBudgetMaximumRangeRule(8.9, 738.8),
                        new RenewalBudgetCostCenterLengthRule(255),
                        new RenewalBudgetTitleLengthRule(64),
                        new RenewalBudgetCreatedAtRangeRule(120, 255),
                        new RenewalBudgetCodeLengthRule(16),
                        new RenewalBudgetExposureRangeRule(0.8, 3871.2))));
    }
}
