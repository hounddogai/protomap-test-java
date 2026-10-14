package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverVariancePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        CappedDriverVariancePhoneLengthRule rule = new CappedDriverVariancePhoneLengthRule(86400);
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
