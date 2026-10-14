package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractBundleRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        BatchedContractBundleRequiredLocaleRule rule = new BatchedContractBundleRequiredLocaleRule("batched contract bundle needs this field");
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
