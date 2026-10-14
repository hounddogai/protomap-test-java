package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRequestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CovenantRequestRevisionRangeRule rule = new CovenantRequestRevisionRangeRule(80, 120);
        CovenantRequest item = CovenantRequests.newCovenantRequest("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
