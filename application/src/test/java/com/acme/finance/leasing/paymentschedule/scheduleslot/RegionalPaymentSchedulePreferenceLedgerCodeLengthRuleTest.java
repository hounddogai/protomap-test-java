package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPaymentSchedulePreferenceLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        RegionalPaymentSchedulePreferenceLedgerCodeLengthRule rule = new RegionalPaymentSchedulePreferenceLedgerCodeLengthRule(120);
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("x", "y");
        item.setLedgerCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
