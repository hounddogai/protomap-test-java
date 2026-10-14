package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public final class ContractPolicyRules {
    private ContractPolicyRules() {}

    public static ContractPolicyValidator defaultContractPolicyValidator() {
        return new ContractPolicyValidator(
                new ArrayList<>(List.of(
                        new ContractPolicyRatioRangeRule(4.8, 1381.4),
                        new ContractPolicyRequiredNameRule("contract policy needs a value"),
                        new ContractPolicyRequiredSourceRule("contract policy needs a value"),
                        new ContractPolicyRequiredCodeRule("contract policy needs an entry"),
                        new ContractPolicySourceLengthRule(120))));
    }
}
