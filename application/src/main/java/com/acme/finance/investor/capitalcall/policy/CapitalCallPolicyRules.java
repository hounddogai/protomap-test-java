package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallPolicyRules {
    private CapitalCallPolicyRules() {}

    public static CapitalCallPolicyValidator defaultCapitalCallPolicyValidator() {
        return new CapitalCallPolicyValidator(
                new ArrayList<>(List.of(
                        new CapitalCallPolicyLabelLengthRule(64),
                        new CapitalCallPolicyRequiredLabelRule("capital call policy needs an entry"),
                        new CapitalCallPolicySegmentLengthRule(86400))));
    }
}
