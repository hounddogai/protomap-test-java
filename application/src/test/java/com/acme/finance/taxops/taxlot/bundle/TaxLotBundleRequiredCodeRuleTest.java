package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotBundleRequiredCodeRule rule = new TaxLotBundleRequiredCodeRule("tax lot bundle needs an entry");
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
