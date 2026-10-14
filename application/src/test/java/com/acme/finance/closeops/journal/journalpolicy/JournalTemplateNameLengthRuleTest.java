package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        JournalTemplateNameLengthRule rule = new JournalTemplateNameLengthRule(1000);
        JournalTemplate item = JournalTemplates.newJournalTemplate("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
