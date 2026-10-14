package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationEstimateRules {
    private AmortizationEstimateRules() {}

    public static AmortizationEstimateValidator defaultAmortizationEstimateValidator() {
        return new AmortizationEstimateValidator(
                new ArrayList<>(List.of(
                        new AmortizationEstimateMinimumRangeRule(3.9, 3232.0),
                        new AmortizationEstimateAmountRangeRule(1.4, 2425.9),
                        new AmortizationEstimateLabelLengthRule(255),
                        new AmortizationEstimateRequiredLabelRule("amortization estimate needs this field"),
                        new AmortizationEstimateSequenceRangeRule(64, 86400))));
    }
}
