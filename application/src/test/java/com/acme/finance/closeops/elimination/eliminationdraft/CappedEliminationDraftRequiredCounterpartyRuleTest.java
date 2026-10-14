package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationDraftRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        CappedEliminationDraftRequiredCounterpartyRule rule = new CappedEliminationDraftRequiredCounterpartyRule("capped elimination draft needs a value");
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
