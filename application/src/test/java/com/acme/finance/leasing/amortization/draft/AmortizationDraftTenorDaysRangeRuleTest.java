package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationDraftTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AmortizationDraftTenorDaysRangeRule rule = new AmortizationDraftTenorDaysRangeRule(32, 86400);
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
