package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolEstimateRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        PoolEstimateRequiredCounterpartyRule rule = new PoolEstimateRequiredCounterpartyRule("pool estimate needs a value");
        PoolEstimate item = PoolEstimates.newPoolEstimate("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
