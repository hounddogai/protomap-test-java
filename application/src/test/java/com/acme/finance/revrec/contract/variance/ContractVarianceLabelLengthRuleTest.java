package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ContractVarianceLabelLengthRule rule = new ContractVarianceLabelLengthRule(16);
        ContractVariance item = ContractVariances.newContractVariance("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
