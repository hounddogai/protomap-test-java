package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleClaimInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ScheduleClaimInterestRateRangeRule rule = new ScheduleClaimInterestRateRangeRule(0.1, 4146.5);
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("x", "y");
        item.setInterestRate(4148.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
