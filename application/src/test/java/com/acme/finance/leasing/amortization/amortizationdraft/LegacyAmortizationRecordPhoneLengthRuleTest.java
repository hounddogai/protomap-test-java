package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationRecordPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        LegacyAmortizationRecordPhoneLengthRule rule = new LegacyAmortizationRecordPhoneLengthRule(86400);
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
