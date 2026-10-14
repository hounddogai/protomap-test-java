package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractVarianceCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ContractVarianceCostCenterLengthRule rule = new ContractVarianceCostCenterLengthRule(86400);
        ContractVariance item = ContractVariances.newContractVariance("x", "y");
        item.setCostCenter("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
