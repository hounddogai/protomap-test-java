package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalNexusDigestRequiredTitleRule rule = new GlobalNexusDigestRequiredTitleRule("global nexus digest needs an entry");
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
