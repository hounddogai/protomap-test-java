package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFundSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingFundSlotRequiredCodeRule rule = new PendingFundSlotRequiredCodeRule("pending fund slot needs an entry");
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
