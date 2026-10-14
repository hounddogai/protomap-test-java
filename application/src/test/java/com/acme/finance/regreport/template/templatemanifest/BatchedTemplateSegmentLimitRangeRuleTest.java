package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTemplateSegmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        BatchedTemplateSegmentLimitRangeRule rule = new BatchedTemplateSegmentLimitRangeRule(64, 80);
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
