package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantVarianceUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        CovenantVarianceUpdatedAtRangeRule rule = new CovenantVarianceUpdatedAtRangeRule(1000, 86400);
        CovenantVariance item = CovenantVariances.newCovenantVariance("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
