package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSegmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        TemplateSegmentRequiredReviewerRule rule = new TemplateSegmentRequiredReviewerRule("template segment needs a value");
        TemplateSegment item = TemplateSegments.newTemplateSegment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
