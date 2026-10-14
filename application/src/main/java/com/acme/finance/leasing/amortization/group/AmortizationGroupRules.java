package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationGroupRules {
    private AmortizationGroupRules() {}

    public static AmortizationGroupValidator defaultAmortizationGroupValidator() {
        return new AmortizationGroupValidator(
                new ArrayList<>(List.of(
                        new AmortizationGroupRequiredCodeRule("amortization group needs a value"),
                        new AmortizationGroupRequiredTitleRule("amortization group needs an entry"),
                        new AmortizationGroupAllowedCodeRule(new ArrayList<>(List.of("weighted", "fallback", "default"))))));
    }
}
