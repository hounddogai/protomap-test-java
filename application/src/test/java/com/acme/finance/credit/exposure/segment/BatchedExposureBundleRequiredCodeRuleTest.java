package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedExposureBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedExposureBundleRequiredCodeRule rule = new BatchedExposureBundleRequiredCodeRule("batched exposure bundle needs this field");
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
