package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseDigestWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        PeriodCloseDigestWeightRangeRule rule = new PeriodCloseDigestWeightRangeRule(0.1, 2257.2);
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("x", "y");
        item.setWeight(2258.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
