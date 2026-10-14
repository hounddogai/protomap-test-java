package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        SeasonalDriverVarianceGlAccountLengthRule rule = new SeasonalDriverVarianceGlAccountLengthRule(64);
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
