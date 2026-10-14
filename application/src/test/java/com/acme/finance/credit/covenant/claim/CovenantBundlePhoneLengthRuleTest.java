package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBundlePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        CovenantBundlePhoneLengthRule rule = new CovenantBundlePhoneLengthRule(86400);
        CovenantBundle item = CovenantBundles.newCovenantBundle("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
