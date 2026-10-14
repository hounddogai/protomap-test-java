package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractRollupRequiredCodeRule rule = new ContractRollupRequiredCodeRule("contract rollup needs a value");
        ContractRollup item = ContractRollups.newContractRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
