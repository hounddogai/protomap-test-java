package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalNexusDigestCodeLengthRule rule = new GlobalNexusDigestCodeLengthRule(255);
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
