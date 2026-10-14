package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalNexusDigestTitleLengthRule rule = new GlobalNexusDigestTitleLengthRule(16);
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
