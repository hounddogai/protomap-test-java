package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        LenientRemeasurementLedgerExternalRefLengthRule rule = new LenientRemeasurementLedgerExternalRefLengthRule(16);
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("x", "y");
        item.setExternalRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
