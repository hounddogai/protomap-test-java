package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationPolicyRules {
    private AmortizationPolicyRules() {}

    public static AmortizationPolicyValidator defaultAmortizationPolicyValidator() {
        return new AmortizationPolicyValidator(
                new ArrayList<>(List.of(
                        new AmortizationPolicyCodePrefixRule("OPS"),
                        new AmortizationPolicyRequiredCodeRule("amortization policy needs an entry"),
                        new AmortizationPolicyAllowedNameRule(new ArrayList<>(List.of("pending", "regional"))),
                        new AmortizationPolicyCodeLengthRule(255),
                        new AmortizationPolicyRequiredNameRule("amortization policy needs this field"))));
    }
}
