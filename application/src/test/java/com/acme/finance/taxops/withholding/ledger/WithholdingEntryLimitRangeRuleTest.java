package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingEntryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        WithholdingEntryLimitRangeRule rule = new WithholdingEntryLimitRangeRule(80, 80);
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
