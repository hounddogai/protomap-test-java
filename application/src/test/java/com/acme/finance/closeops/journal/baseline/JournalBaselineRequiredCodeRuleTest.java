package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalBaselineRequiredCodeRule rule = new JournalBaselineRequiredCodeRule("journal baseline needs a value");
        JournalBaseline item = JournalBaselines.newJournalBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
