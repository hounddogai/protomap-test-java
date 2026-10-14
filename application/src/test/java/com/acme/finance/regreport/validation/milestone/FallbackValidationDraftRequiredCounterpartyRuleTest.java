package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationDraftRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        FallbackValidationDraftRequiredCounterpartyRule rule = new FallbackValidationDraftRequiredCounterpartyRule("fallback validation draft needs an entry");
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
