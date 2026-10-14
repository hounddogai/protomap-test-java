package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingTemplateSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        WithholdingTemplateSegmentLengthRule rule = new WithholdingTemplateSegmentLengthRule(3600);
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
