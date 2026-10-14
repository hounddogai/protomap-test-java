package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationProfileRules {
    private AmortizationProfileRules() {}

    public static AmortizationProfileValidator defaultAmortizationProfileValidator() {
        return new AmortizationProfileValidator(
                new ArrayList<>(List.of(
                        new AmortizationProfileRetriesRangeRule(64, 120),
                        new AmortizationProfileLabelLengthRule(1000),
                        new AmortizationProfileTaxRateRangeRule(8.6, 3809.1),
                        new AmortizationProfileSourceLengthRule(86400),
                        new AmortizationProfileRequiredLabelRule("amortization profile needs a value"),
                        new AmortizationProfileCodeLengthRule(86400))));
    }
}
