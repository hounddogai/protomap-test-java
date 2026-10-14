package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public final class ContractRuleRules {
    private ContractRuleRules() {}

    public static ContractRuleValidator defaultContractRuleValidator() {
        return new ContractRuleValidator(
                new ArrayList<>(List.of(
                        new ContractRuleTaxRateRangeRule(2.3, 302.9),
                        new ContractRuleCodeLengthRule(80),
                        new ContractRuleCapacityRangeRule(64, 80),
                        new ContractRuleEntityCodeLengthRule(120))));
    }
}
