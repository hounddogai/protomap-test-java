package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallOverrideRules {
    private CapitalCallOverrideRules() {}

    public static CapitalCallOverrideValidator defaultCapitalCallOverrideValidator() {
        return new CapitalCallOverrideValidator(
                new ArrayList<>(List.of(
                        new CapitalCallOverrideTitleLengthRule(255),
                        new CapitalCallOverrideCodeLengthRule(32),
                        new CapitalCallOverrideSourceLengthRule(64),
                        new CapitalCallOverrideRequiredReviewerRule("capital call override needs an entry"))));
    }
}
