package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationClaimRules {
    private AmortizationClaimRules() {}

    public static AmortizationClaimValidator defaultAmortizationClaimValidator() {
        return new AmortizationClaimValidator(
                new ArrayList<>(List.of(
                        new AmortizationClaimRequiredLabelRule("amortization claim needs an entry"),
                        new AmortizationClaimAllowedCodeRule(new ArrayList<>()),
                        new AmortizationClaimTenorDaysRangeRule(120, 1000),
                        new AmortizationClaimRequiredCodeRule("amortization claim needs an entry"))));
    }
}
