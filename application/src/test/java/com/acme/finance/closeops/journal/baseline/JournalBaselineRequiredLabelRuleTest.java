package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        JournalBaselineRequiredLabelRule rule = new JournalBaselineRequiredLabelRule("journal baseline needs this field");
        JournalBaseline item = JournalBaselines.newJournalBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
