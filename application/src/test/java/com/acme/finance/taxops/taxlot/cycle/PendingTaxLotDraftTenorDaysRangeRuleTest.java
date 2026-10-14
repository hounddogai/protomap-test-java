package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotDraftTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PendingTaxLotDraftTenorDaysRangeRule rule = new PendingTaxLotDraftTenorDaysRangeRule(255, 1000);
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
