package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceScheduleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        StandalonePriceScheduleRequiredInvoiceRefRule rule = new StandalonePriceScheduleRequiredInvoiceRefRule("standalone price schedule needs an entry");
        StandalonePriceSchedule item = StandalonePriceSchedules.newStandalonePriceSchedule("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
