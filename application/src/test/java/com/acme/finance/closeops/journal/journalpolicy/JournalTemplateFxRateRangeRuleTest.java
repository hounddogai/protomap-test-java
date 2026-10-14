package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalTemplateFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        JournalTemplateFxRateRangeRule rule = new JournalTemplateFxRateRangeRule(1.7, 4845.3);
        JournalTemplate item = JournalTemplates.newJournalTemplate("x", "y");
        item.setFxRate(4846.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
