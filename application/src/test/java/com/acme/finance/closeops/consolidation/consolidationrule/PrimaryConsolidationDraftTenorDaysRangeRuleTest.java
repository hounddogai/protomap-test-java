package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PrimaryConsolidationDraftTenorDaysRangeRule rule = new PrimaryConsolidationDraftTenorDaysRangeRule(32, 255);
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
