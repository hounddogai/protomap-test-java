package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallBundleRules {
    private CapitalCallBundleRules() {}

    public static CapitalCallBundleValidator defaultCapitalCallBundleValidator() {
        return new CapitalCallBundleValidator(
                new ArrayList<>(List.of(
                        new CapitalCallBundleCodeLengthRule(32),
                        new CapitalCallBundleAllowedCountryRule(new ArrayList<>(List.of("fallback", "adaptive"))),
                        new CapitalCallBundleRetriesRangeRule(80, 80),
                        new CapitalCallBundleCodePrefixRule("X"),
                        new CapitalCallBundleRequiredLabelRule("capital call bundle needs this field"))));
    }
}
