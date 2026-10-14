package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallMilestoneRules {
    private CapitalCallMilestoneRules() {}

    public static CapitalCallMilestoneValidator defaultCapitalCallMilestoneValidator() {
        return new CapitalCallMilestoneValidator(
                new ArrayList<>(List.of(
                        new CapitalCallMilestoneRequiredLabelRule("capital call milestone needs an entry"),
                        new CapitalCallMilestoneCodePrefixRule("Q"),
                        new CapitalCallMilestoneRequiredCodeRule("capital call milestone needs an entry"),
                        new CapitalCallMilestoneCodeLengthRule(1000))));
    }
}
