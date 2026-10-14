package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationDraftRequiredCodeRule rule = new AmortizationDraftRequiredCodeRule("amortization draft needs this field");
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
