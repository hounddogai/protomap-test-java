package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTemplateTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        SubmissionTemplateTimezoneLengthRule rule = new SubmissionTemplateTimezoneLengthRule(255);
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
