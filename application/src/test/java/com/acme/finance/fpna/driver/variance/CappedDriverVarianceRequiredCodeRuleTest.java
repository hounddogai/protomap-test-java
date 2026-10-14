package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedDriverVarianceRequiredCodeRule rule = new CappedDriverVarianceRequiredCodeRule("capped driver variance needs this field");
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
