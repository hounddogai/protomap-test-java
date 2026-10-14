package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallRequestRules {
    private CapitalCallRequestRules() {}

    public static CapitalCallRequestValidator defaultCapitalCallRequestValidator() {
        return new CapitalCallRequestValidator(
                new ArrayList<>(List.of(
                        new CapitalCallRequestAllowedCodeRule(new ArrayList<>(List.of("default", "tiered"))),
                        new CapitalCallRequestRequiredTitleRule("capital call request needs an entry"),
                        new CapitalCallRequestRequiredCodeRule("capital call request needs an entry"),
                        new CapitalCallRequestChannelLengthRule(32))));
    }
}
