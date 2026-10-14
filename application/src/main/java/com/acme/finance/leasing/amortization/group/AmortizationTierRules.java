package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationTierRules {
    private AmortizationTierRules() {}

    public static AmortizationTierValidator defaultAmortizationTierValidator() {
        return new AmortizationTierValidator(
                new ArrayList<>(List.of(
                        new AmortizationTierLabelLengthRule(1000),
                        new AmortizationTierMarginRangeRule(5.1, 4674.3),
                        new AmortizationTierRequiredDescriptionRule("amortization tier needs a value"),
                        new AmortizationTierSegmentLengthRule(255))));
    }
}
