package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachRequestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        LimitBreachRequestRequiredExternalRefRule rule = new LimitBreachRequestRequiredExternalRefRule("limit breach request needs this field");
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
