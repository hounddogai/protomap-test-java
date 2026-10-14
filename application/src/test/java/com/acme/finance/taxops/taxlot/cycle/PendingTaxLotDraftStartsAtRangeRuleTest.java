package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotDraftStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PendingTaxLotDraftStartsAtRangeRule rule = new PendingTaxLotDraftStartsAtRangeRule(32, 80);
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
