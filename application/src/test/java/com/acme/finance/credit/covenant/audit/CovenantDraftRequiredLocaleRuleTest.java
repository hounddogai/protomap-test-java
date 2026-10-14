package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantDraftRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        CovenantDraftRequiredLocaleRule rule = new CovenantDraftRequiredLocaleRule("covenant draft needs a value");
        CovenantDraft item = CovenantDrafts.newCovenantDraft("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
