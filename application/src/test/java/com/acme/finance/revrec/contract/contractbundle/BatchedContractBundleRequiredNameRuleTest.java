package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedContractBundleRequiredNameRule rule = new BatchedContractBundleRequiredNameRule("batched contract bundle needs an entry");
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
