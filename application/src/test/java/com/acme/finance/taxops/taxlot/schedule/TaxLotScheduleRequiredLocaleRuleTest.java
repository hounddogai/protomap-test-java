package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotScheduleRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        TaxLotScheduleRequiredLocaleRule rule = new TaxLotScheduleRequiredLocaleRule("tax lot schedule needs an entry");
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
