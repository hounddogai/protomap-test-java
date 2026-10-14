package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateScoreSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        TemplateScoreSourceLengthRule rule = new TemplateScoreSourceLengthRule(1000);
        TemplateScore item = TemplateScores.newTemplateScore("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
