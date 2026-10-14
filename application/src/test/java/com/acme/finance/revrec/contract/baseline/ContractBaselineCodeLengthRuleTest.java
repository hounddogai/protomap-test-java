package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractBaselineCodeLengthRule rule = new ContractBaselineCodeLengthRule(120);
        ContractBaseline item = ContractBaselines.newContractBaseline("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
