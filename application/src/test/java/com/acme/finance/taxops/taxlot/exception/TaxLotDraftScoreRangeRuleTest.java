package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        TaxLotDraftScoreRangeRule rule = new TaxLotDraftScoreRangeRule(3.6, 661.7);
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("x", "y");
        item.setScore(663.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
