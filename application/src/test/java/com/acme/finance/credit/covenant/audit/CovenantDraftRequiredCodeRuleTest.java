package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantDraftRequiredCodeRule rule = new CovenantDraftRequiredCodeRule("covenant draft needs this field");
        CovenantDraft item = CovenantDrafts.newCovenantDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
