package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedEliminationDraftRequiredCodeRule rule = new CappedEliminationDraftRequiredCodeRule("capped elimination draft needs an entry");
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
