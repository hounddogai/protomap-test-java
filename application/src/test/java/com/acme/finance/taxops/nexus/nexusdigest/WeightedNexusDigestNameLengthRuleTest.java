package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedNexusDigestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedNexusDigestNameLengthRule rule = new WeightedNexusDigestNameLengthRule(120);
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
