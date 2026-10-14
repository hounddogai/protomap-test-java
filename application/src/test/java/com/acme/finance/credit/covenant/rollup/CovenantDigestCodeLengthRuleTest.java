package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantDigestCodeLengthRule rule = new CovenantDigestCodeLengthRule(80);
        CovenantDigest item = CovenantDigests.newCovenantDigest("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
