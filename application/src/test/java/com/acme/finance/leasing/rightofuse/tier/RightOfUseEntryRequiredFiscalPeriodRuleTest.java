package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseEntryRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RightOfUseEntryRequiredFiscalPeriodRule rule = new RightOfUseEntryRequiredFiscalPeriodRule("right of use entry needs this field");
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
