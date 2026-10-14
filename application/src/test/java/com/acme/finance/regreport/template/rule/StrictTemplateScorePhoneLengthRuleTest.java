package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTemplateScorePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        StrictTemplateScorePhoneLengthRule rule = new StrictTemplateScorePhoneLengthRule(1000);
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("x", "y");
        item.setPhone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
