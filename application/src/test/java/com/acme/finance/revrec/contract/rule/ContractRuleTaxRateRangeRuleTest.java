package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRuleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ContractRuleTaxRateRangeRule rule = new ContractRuleTaxRateRangeRule(9.1, 3352.0);
        ContractRule item = ContractRules.newContractRule("x", "y");
        item.setTaxRate(3353.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
