package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionWindowCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        DistributionWindowCounterpartyLengthRule rule = new DistributionWindowCounterpartyLengthRule(120);
        DistributionWindow item = DistributionWindows.newDistributionWindow("x", "y");
        item.setCounterparty("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
