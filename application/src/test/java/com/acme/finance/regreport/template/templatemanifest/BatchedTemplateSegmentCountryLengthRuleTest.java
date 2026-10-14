package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTemplateSegmentCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        BatchedTemplateSegmentCountryLengthRule rule = new BatchedTemplateSegmentCountryLengthRule(16);
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("x", "y");
        item.setCountry("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
