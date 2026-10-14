package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public final class DefaultContractRequestRules {
    private DefaultContractRequestRules() {}

    public static DefaultContractRequestValidator defaultDefaultContractRequestValidator() {
        return new DefaultContractRequestValidator(
                new ArrayList<>(List.of(
                        new DefaultContractRequestCodePrefixRule("Q"),
                        new DefaultContractRequestGlAccountLengthRule(64),
                        new DefaultContractRequestCodeLengthRule(120),
                        new DefaultContractRequestRequiredLabelRule("default contract request needs a value"),
                        new DefaultContractRequestMaximumRangeRule(7.8, 3983.6),
                        new DefaultContractRequestRequiredGlAccountRule("default contract request needs this field"))));
    }
}
