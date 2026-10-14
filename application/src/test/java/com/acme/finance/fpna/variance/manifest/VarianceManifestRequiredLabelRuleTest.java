package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceManifestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VarianceManifestRequiredLabelRule rule = new VarianceManifestRequiredLabelRule("variance manifest needs a value");
        VarianceManifest item = VarianceManifests.newVarianceManifest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
