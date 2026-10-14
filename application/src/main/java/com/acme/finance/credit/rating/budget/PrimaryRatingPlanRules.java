package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRatingPlanRules {
    private PrimaryRatingPlanRules() {}

    public static PrimaryRatingPlanValidator defaultPrimaryRatingPlanValidator() {
        return new PrimaryRatingPlanValidator(
                new ArrayList<>(List.of(
                        new PrimaryRatingPlanInterestRateRangeRule(8.8, 2206.5),
                        new PrimaryRatingPlanLabelLengthRule(16),
                        new PrimaryRatingPlanCodeLengthRule(32),
                        new PrimaryRatingPlanCostRangeRule(1.2, 302.2))));
    }
}
