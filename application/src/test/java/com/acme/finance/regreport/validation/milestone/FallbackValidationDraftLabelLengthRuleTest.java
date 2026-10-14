package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackValidationDraftLabelLengthRule rule = new FallbackValidationDraftLabelLengthRule(80);
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
