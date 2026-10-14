package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public final class ManualAmortizationDigestRules {
    private ManualAmortizationDigestRules() {}

    public static ManualAmortizationDigestValidator defaultManualAmortizationDigestValidator() {
        return new ManualAmortizationDigestValidator(
                new ArrayList<>(List.of(
                        new ManualAmortizationDigestRequiredCodeRule("manual amortization digest needs an entry"),
                        new ManualAmortizationDigestLabelLengthRule(80),
                        new ManualAmortizationDigestAttemptsRangeRule(64, 3600))));
    }
}
