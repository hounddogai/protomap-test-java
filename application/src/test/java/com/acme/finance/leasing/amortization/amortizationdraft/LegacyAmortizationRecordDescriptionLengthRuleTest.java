package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationRecordDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        LegacyAmortizationRecordDescriptionLengthRule rule = new LegacyAmortizationRecordDescriptionLengthRule(64);
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
