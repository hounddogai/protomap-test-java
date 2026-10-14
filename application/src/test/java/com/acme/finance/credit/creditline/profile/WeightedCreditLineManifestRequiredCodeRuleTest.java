package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedCreditLineManifestRequiredCodeRule rule = new WeightedCreditLineManifestRequiredCodeRule("weighted credit line manifest needs this field");
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
