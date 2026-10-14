package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBundleRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        TaxLotBundleRequiredFiscalPeriodRule rule = new TaxLotBundleRequiredFiscalPeriodRule("tax lot bundle needs this field");
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
