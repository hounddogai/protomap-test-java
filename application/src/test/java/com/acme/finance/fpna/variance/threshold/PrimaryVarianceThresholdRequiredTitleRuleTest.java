package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryVarianceThresholdRequiredTitleRule rule = new PrimaryVarianceThresholdRequiredTitleRule("primary variance threshold needs a value");
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
