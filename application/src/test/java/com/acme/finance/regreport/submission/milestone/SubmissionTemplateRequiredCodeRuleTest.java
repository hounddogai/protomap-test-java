package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionTemplateRequiredCodeRule rule = new SubmissionTemplateRequiredCodeRule("submission template needs this field");
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
