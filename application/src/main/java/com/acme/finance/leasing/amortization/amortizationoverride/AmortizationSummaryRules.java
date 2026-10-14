package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationSummaryRules {
    private AmortizationSummaryRules() {}

    public static AmortizationSummaryValidator defaultAmortizationSummaryValidator() {
        return new AmortizationSummaryValidator(
                new ArrayList<>(List.of(
                        new AmortizationSummaryRequiredGlAccountRule("amortization summary needs an entry"),
                        new AmortizationSummaryCodePrefixRule("REF"),
                        new AmortizationSummaryCodeLengthRule(80),
                        new AmortizationSummaryLabelLengthRule(32),
                        new AmortizationSummaryAmountRangeRule(4.7, 2361.4),
                        new AmortizationSummaryRequiredCodeRule("amortization summary needs this field"))));
    }
}
