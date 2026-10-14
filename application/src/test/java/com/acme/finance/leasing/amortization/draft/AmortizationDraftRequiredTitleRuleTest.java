package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AmortizationDraftRequiredTitleRule rule = new AmortizationDraftRequiredTitleRule("amortization draft needs this field");
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
