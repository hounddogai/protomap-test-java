package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        LenientRemeasurementLedgerRequiredExternalRefRule rule = new LenientRemeasurementLedgerRequiredExternalRefRule("lenient remeasurement ledger needs a value");
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
