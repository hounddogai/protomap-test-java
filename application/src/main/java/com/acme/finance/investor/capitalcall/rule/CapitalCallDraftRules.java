package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallDraftRules {
    private CapitalCallDraftRules() {}

    public static CapitalCallDraftValidator defaultCapitalCallDraftValidator() {
        return new CapitalCallDraftValidator(
                new ArrayList<>(List.of(
                        new CapitalCallDraftRequiredCodeRule("capital call draft needs an entry"),
                        new CapitalCallDraftCodeLengthRule(64),
                        new CapitalCallDraftAllowedContactEmailRule(new ArrayList<>(List.of("batched", "seasonal"))))));
    }
}
