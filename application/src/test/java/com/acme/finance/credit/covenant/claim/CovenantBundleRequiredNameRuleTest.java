package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantBundleRequiredNameRule rule = new CovenantBundleRequiredNameRule("covenant bundle needs an entry");
        CovenantBundle item = CovenantBundles.newCovenantBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
