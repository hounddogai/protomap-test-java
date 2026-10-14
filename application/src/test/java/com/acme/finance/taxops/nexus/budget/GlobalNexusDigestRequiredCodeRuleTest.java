package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalNexusDigestRequiredCodeRule rule = new GlobalNexusDigestRequiredCodeRule("global nexus digest needs a value");
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
