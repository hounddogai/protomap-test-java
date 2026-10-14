package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnDraftAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        TaxReturnDraftAmountRangeRule rule = new TaxReturnDraftAmountRangeRule(4.1, 2575.5);
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("x", "y");
        item.setAmount(2577.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
