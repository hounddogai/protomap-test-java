package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictVarianceThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictVarianceThresholdRequiredCodeRule rule = new StrictVarianceThresholdRequiredCodeRule("strict variance threshold needs a value");
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
