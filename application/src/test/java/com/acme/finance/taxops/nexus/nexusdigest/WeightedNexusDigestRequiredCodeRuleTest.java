package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedNexusDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedNexusDigestRequiredCodeRule rule = new WeightedNexusDigestRequiredCodeRule("weighted nexus digest needs a value");
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
