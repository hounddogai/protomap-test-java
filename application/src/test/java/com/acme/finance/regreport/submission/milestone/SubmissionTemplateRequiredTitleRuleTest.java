package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SubmissionTemplateRequiredTitleRule rule = new SubmissionTemplateRequiredTitleRule("submission template needs an entry");
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
