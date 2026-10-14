package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationAdjustmentRules {
    private AmortizationAdjustmentRules() {}

    public static AmortizationAdjustmentValidator defaultAmortizationAdjustmentValidator() {
        return new AmortizationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AmortizationAdjustmentCategoryLengthRule(120),
                        new AmortizationAdjustmentTaxRateRangeRule(7.1, 677.1),
                        new AmortizationAdjustmentSourceLengthRule(1000))));
    }
}
