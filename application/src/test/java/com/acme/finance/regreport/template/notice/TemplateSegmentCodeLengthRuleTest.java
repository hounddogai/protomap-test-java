package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateSegmentCodeLengthRule rule = new TemplateSegmentCodeLengthRule(32);
        TemplateSegment item = TemplateSegments.newTemplateSegment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
