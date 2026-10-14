package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedBillingSegmentRules {
    private WeightedBillingSegmentRules() {}

    public static WeightedBillingSegmentValidator defaultWeightedBillingSegmentValidator() {
        return new WeightedBillingSegmentValidator(
                new ArrayList<>(List.of(
                        new WeightedBillingSegmentBudgetRangeRule(7.5, 446.8),
                        new WeightedBillingSegmentRequiredCountryRule("weighted billing segment needs this field"),
                        new WeightedBillingSegmentCostCenterLengthRule(120),
                        new WeightedBillingSegmentCountryLengthRule(64),
                        new WeightedBillingSegmentExpiresAtRangeRule(80, 255))));
    }
}
