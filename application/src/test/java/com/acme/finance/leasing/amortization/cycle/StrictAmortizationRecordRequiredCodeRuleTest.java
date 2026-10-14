package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAmortizationRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictAmortizationRecordRequiredCodeRule rule = new StrictAmortizationRecordRequiredCodeRule("strict amortization record needs this field");
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
