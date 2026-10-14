package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TemplateSegmentNameLengthRule rule = new TemplateSegmentNameLengthRule(64);
        TemplateSegment item = TemplateSegments.newTemplateSegment("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
