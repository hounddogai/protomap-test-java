package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryNavDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryNavDraftRequiredLabelRule rule = new PrimaryNavDraftRequiredLabelRule("primary nav draft needs a value");
        PrimaryNavDraft item = PrimaryNavDrafts.newPrimaryNavDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
