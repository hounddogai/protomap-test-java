package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotScheduleLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        TaxLotScheduleLocaleLengthRule rule = new TaxLotScheduleLocaleLengthRule(32);
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("x", "y");
        item.setLocale("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
