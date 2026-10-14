package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationThresholdRules {
    private AmortizationThresholdRules() {}

    public static AmortizationThresholdValidator defaultAmortizationThresholdValidator() {
        return new AmortizationThresholdValidator(
                new ArrayList<>(List.of(
                        new AmortizationThresholdCapacityRangeRule(32, 86400),
                        new AmortizationThresholdRequiredEntityCodeRule("amortization threshold needs a value"),
                        new AmortizationThresholdCodeLengthRule(120),
                        new AmortizationThresholdRequiredChecksumRule("amortization threshold needs an entry"),
                        new AmortizationThresholdRequiredNameRule("amortization threshold needs an entry"),
                        new AmortizationThresholdNameLengthRule(120))));
    }
}
