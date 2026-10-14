package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTaxReturnDraftTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        LenientTaxReturnDraftTaxRateRangeRule rule = new LenientTaxReturnDraftTaxRateRangeRule(0.5, 2633.2);
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("x", "y");
        item.setTaxRate(2634.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
