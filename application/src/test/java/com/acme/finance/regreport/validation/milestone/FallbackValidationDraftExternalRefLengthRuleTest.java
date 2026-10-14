package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationDraftExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        FallbackValidationDraftExternalRefLengthRule rule = new FallbackValidationDraftExternalRefLengthRule(32);
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("x", "y");
        item.setExternalRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
