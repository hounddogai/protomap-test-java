package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachDraftRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        LimitBreachDraftRequiredDescriptionRule rule = new LimitBreachDraftRequiredDescriptionRule("limit breach draft needs this field");
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
