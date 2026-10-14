package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationBaselineRules {
    private AmortizationBaselineRules() {}

    public static AmortizationBaselineValidator defaultAmortizationBaselineValidator() {
        return new AmortizationBaselineValidator(
                new ArrayList<>(List.of(
                        new AmortizationBaselineCapacityRangeRule(64, 1000),
                        new AmortizationBaselineRequiredInvoiceRefRule("amortization baseline needs a value"),
                        new AmortizationBaselineAllowedInvoiceRefRule(new ArrayList<>()),
                        new AmortizationBaselineLabelLengthRule(64),
                        new AmortizationBaselineRequiredUnitRule("amortization baseline needs a value"),
                        new AmortizationBaselineRequiredCodeRule("amortization baseline needs a value"))));
    }
}
