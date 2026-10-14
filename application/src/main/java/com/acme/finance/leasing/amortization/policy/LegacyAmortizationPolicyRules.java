package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAmortizationPolicyRules {
    private LegacyAmortizationPolicyRules() {}

    public static LegacyAmortizationPolicyValidator defaultLegacyAmortizationPolicyValidator() {
        return new LegacyAmortizationPolicyValidator(
                new ArrayList<>(List.of(
                        new LegacyAmortizationPolicyRequiredCodeRule("legacy amortization policy needs a value"),
                        new LegacyAmortizationPolicyRequiredLabelRule("legacy amortization policy needs a value"),
                        new LegacyAmortizationPolicyOwnerIdLengthRule(1000),
                        new LegacyAmortizationPolicyCodeLengthRule(16),
                        new LegacyAmortizationPolicyAmountRangeRule(0.5, 4742.0))));
    }
}
