package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedExposureBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedExposureBundleCodeLengthRule rule = new BatchedExposureBundleCodeLengthRule(255);
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
