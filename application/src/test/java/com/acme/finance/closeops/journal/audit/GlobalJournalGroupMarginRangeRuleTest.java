package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalJournalGroupMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        GlobalJournalGroupMarginRangeRule rule = new GlobalJournalGroupMarginRangeRule(4.1, 93.9);
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("x", "y");
        item.setMargin(95.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
