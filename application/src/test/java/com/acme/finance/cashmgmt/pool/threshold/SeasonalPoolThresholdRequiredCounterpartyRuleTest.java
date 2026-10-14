package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPoolThresholdRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        SeasonalPoolThresholdRequiredCounterpartyRule rule = new SeasonalPoolThresholdRequiredCounterpartyRule("seasonal pool threshold needs this field");
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
