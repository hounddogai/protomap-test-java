package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedExposureBundleRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        BatchedExposureBundleRequiredDescriptionRule rule = new BatchedExposureBundleRequiredDescriptionRule("batched exposure bundle needs a value");
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
