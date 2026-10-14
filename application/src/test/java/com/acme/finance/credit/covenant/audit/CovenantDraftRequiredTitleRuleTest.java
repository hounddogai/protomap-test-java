package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CovenantDraftRequiredTitleRule rule = new CovenantDraftRequiredTitleRule("covenant draft needs a value");
        CovenantDraft item = CovenantDrafts.newCovenantDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
