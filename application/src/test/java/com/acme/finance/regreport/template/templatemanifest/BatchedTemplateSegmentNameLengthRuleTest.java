package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTemplateSegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedTemplateSegmentNameLengthRule rule = new BatchedTemplateSegmentNameLengthRule(1000);
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
