package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractBundleRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        BatchedContractBundleRequiredPhoneRule rule = new BatchedContractBundleRequiredPhoneRule("batched contract bundle needs a value");
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
