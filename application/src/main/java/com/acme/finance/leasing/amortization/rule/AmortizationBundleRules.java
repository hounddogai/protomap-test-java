package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationBundleRules {
    private AmortizationBundleRules() {}

    public static AmortizationBundleValidator defaultAmortizationBundleValidator() {
        return new AmortizationBundleValidator(
                new ArrayList<>(List.of(
                        new AmortizationBundleRequiredNameRule("amortization bundle needs this field"),
                        new AmortizationBundleNameLengthRule(255),
                        new AmortizationBundleApprovalLimitRangeRule(5.0, 1515.4))));
    }
}
