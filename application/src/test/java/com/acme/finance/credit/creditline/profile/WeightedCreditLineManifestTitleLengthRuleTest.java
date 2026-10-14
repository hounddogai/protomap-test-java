package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedCreditLineManifestTitleLengthRule rule = new WeightedCreditLineManifestTitleLengthRule(64);
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
