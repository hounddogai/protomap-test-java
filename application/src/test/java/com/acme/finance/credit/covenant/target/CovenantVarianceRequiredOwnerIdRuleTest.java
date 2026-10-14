package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantVarianceRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        CovenantVarianceRequiredOwnerIdRule rule = new CovenantVarianceRequiredOwnerIdRule("covenant variance needs a value");
        CovenantVariance item = CovenantVariances.newCovenantVariance("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
