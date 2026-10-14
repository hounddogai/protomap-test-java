package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRuleCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ContractRuleCapacityRangeRule rule = new ContractRuleCapacityRangeRule(64, 1000);
        ContractRule item = ContractRules.newContractRule("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
