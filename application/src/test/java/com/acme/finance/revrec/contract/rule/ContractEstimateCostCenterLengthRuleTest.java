package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractEstimateCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ContractEstimateCostCenterLengthRule rule = new ContractEstimateCostCenterLengthRule(255);
        ContractEstimate item = ContractEstimates.newContractEstimate("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
