package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBundleFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        TaxLotBundleFiscalPeriodLengthRule rule = new TaxLotBundleFiscalPeriodLengthRule(3600);
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("x", "y");
        item.setFiscalPeriod("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
