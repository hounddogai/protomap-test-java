package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedCreditLineManifestRequiredTitleRule rule = new WeightedCreditLineManifestRequiredTitleRule("weighted credit line manifest needs a value");
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
