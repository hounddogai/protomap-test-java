package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientRemeasurementLedgerRequiredCodeRule rule = new LenientRemeasurementLedgerRequiredCodeRule("lenient remeasurement ledger needs this field");
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
