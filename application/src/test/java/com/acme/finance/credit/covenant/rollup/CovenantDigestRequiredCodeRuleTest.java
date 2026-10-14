package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantDigestRequiredCodeRule rule = new CovenantDigestRequiredCodeRule("covenant digest needs a value");
        CovenantDigest item = CovenantDigests.newCovenantDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
