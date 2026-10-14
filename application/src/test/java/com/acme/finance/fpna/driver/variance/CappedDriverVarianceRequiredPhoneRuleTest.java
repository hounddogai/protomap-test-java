package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverVarianceRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        CappedDriverVarianceRequiredPhoneRule rule = new CappedDriverVarianceRequiredPhoneRule("capped driver variance needs a value");
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
