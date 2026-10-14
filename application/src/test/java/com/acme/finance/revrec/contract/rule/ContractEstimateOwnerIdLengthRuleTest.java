package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractEstimateOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ContractEstimateOwnerIdLengthRule rule = new ContractEstimateOwnerIdLengthRule(64);
        ContractEstimate item = ContractEstimates.newContractEstimate("x", "y");
        item.setOwnerId("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
