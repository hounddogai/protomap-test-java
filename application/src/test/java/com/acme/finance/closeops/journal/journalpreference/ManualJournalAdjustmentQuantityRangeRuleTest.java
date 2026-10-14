package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualJournalAdjustmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ManualJournalAdjustmentQuantityRangeRule rule = new ManualJournalAdjustmentQuantityRangeRule(80, 80);
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
