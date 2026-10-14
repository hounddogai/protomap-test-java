package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitEntryDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        SpendLimitEntryDescriptionLengthRule rule = new SpendLimitEntryDescriptionLengthRule(255);
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("x", "y");
        item.setDescription("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
