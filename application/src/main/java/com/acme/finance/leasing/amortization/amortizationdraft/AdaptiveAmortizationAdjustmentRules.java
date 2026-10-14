package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAmortizationAdjustmentRules {
    private AdaptiveAmortizationAdjustmentRules() {}

    public static AdaptiveAmortizationAdjustmentValidator defaultAdaptiveAmortizationAdjustmentValidator() {
        return new AdaptiveAmortizationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAmortizationAdjustmentCodePrefixRule("OPS"),
                        new AdaptiveAmortizationAdjustmentUpdatedAtRangeRule(16, 80),
                        new AdaptiveAmortizationAdjustmentRequiredTitleRule("adaptive amortization adjustment needs a value"),
                        new AdaptiveAmortizationAdjustmentRequiredPhoneRule("adaptive amortization adjustment needs an entry"),
                        new AdaptiveAmortizationAdjustmentRequiredCodeRule("adaptive amortization adjustment needs a value"),
                        new AdaptiveAmortizationAdjustmentWeightRangeRule(8.9, 365.7))));
    }
}
