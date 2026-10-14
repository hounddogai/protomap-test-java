package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDistributionCheckpointCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        AdaptiveDistributionCheckpointCategoryLengthRule rule = new AdaptiveDistributionCheckpointCategoryLengthRule(64);
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("x", "y");
        item.setCategory("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
