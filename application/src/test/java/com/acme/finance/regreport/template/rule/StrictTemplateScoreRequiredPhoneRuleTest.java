package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTemplateScoreRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        StrictTemplateScoreRequiredPhoneRule rule = new StrictTemplateScoreRequiredPhoneRule("strict template score needs a value");
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
