package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAmortizationOverrideRules {
    private PrimaryAmortizationOverrideRules() {}

    public static PrimaryAmortizationOverrideValidator defaultPrimaryAmortizationOverrideValidator() {
        return new PrimaryAmortizationOverrideValidator(
                new ArrayList<>(List.of(
                        new PrimaryAmortizationOverrideRequiredUnitRule("primary amortization override needs an entry"),
                        new PrimaryAmortizationOverrideCodePrefixRule("X"),
                        new PrimaryAmortizationOverrideRequiredTitleRule("primary amortization override needs this field"))));
    }
}
