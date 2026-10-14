package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantRequestRequiredCodeRule rule = new CovenantRequestRequiredCodeRule("covenant request needs this field");
        CovenantRequest item = CovenantRequests.newCovenantRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
