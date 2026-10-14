package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFundSlotRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        PendingFundSlotRequiredTimezoneRule rule = new PendingFundSlotRequiredTimezoneRule("pending fund slot needs a value");
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
