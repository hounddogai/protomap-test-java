package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationDigestRules {
    private AmortizationDigestRules() {}

    public static AmortizationDigestValidator defaultAmortizationDigestValidator() {
        return new AmortizationDigestValidator(
                new ArrayList<>(List.of(
                        new AmortizationDigestNameLengthRule(80),
                        new AmortizationDigestRequiredCurrencyRule("amortization digest needs this field"),
                        new AmortizationDigestRequiredCodeRule("amortization digest needs this field"),
                        new AmortizationDigestDiscountRangeRule(4.0, 2070.7),
                        new AmortizationDigestCodePrefixRule("ACM"))));
    }
}
