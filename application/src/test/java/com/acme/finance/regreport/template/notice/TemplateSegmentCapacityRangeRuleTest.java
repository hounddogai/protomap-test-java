package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSegmentCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        TemplateSegmentCapacityRangeRule rule = new TemplateSegmentCapacityRangeRule(16, 86400);
        TemplateSegment item = TemplateSegments.newTemplateSegment("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
