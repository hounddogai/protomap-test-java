package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationVarianceRules {
    private AmortizationVarianceRules() {}

    public static AmortizationVarianceValidator defaultAmortizationVarianceValidator() {
        return new AmortizationVarianceValidator(
                new ArrayList<>(List.of(
                        new AmortizationVarianceTimezoneLengthRule(64),
                        new AmortizationVarianceNameLengthRule(64),
                        new AmortizationVarianceRequiredCodeRule("amortization variance needs an entry"),
                        new AmortizationVarianceWindowDaysRangeRule(120, 3600),
                        new AmortizationVarianceCodeLengthRule(3600))));
    }
}
