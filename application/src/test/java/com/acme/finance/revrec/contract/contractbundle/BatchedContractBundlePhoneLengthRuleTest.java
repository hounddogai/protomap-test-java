package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractBundlePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        BatchedContractBundlePhoneLengthRule rule = new BatchedContractBundlePhoneLengthRule(16);
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
