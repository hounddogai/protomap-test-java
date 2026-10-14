package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateScoreRequiredTitleRule rule = new TemplateScoreRequiredTitleRule("template score needs a value");
        TemplateScore item = TemplateScores.newTemplateScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
