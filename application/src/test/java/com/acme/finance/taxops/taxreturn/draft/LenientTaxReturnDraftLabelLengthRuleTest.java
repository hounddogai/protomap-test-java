package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxReturnDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientTaxReturnDraftLabelLengthRule rule = new LenientTaxReturnDraftLabelLengthRule(32);
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
