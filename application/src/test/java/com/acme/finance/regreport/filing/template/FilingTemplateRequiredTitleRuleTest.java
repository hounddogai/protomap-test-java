package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingTemplateRequiredTitleRule rule = new FilingTemplateRequiredTitleRule("filing template needs an entry");
        FilingTemplate item = FilingTemplates.newFilingTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
