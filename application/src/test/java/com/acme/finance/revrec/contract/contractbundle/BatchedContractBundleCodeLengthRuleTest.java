package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedContractBundleCodeLengthRule rule = new BatchedContractBundleCodeLengthRule(80);
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
