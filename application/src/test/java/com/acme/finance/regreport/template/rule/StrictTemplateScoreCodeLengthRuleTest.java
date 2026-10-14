package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTemplateScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictTemplateScoreCodeLengthRule rule = new StrictTemplateScoreCodeLengthRule(255);
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
