package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantBundleCodeLengthRule rule = new CovenantBundleCodeLengthRule(1000);
        CovenantBundle item = CovenantBundles.newCovenantBundle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
