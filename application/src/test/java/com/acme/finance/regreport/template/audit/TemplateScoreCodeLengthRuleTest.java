package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateScoreCodeLengthRule rule = new TemplateScoreCodeLengthRule(64);
        TemplateScore item = TemplateScores.newTemplateScore("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
