package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalTemplateCodeLengthRule rule = new JournalTemplateCodeLengthRule(80);
        JournalTemplate item = JournalTemplates.newJournalTemplate("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
