package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateScorePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        TemplateScorePrincipalRangeRule rule = new TemplateScorePrincipalRangeRule(6.5, 3202.9);
        TemplateScore item = TemplateScores.newTemplateScore("x", "y");
        item.setPrincipal(3204.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
