package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedNexusDigestExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        WeightedNexusDigestExternalRefLengthRule rule = new WeightedNexusDigestExternalRefLengthRule(80);
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("x", "y");
        item.setExternalRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
