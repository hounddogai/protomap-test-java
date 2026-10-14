package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotSlotPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        TaxLotSlotPrincipalRangeRule rule = new TaxLotSlotPrincipalRangeRule(7.3, 324.8);
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("x", "y");
        item.setPrincipal(326.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
