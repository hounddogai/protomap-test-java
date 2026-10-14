package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRequestRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        PoolRequestRequiredCountryRule rule = new PoolRequestRequiredCountryRule("pool request needs this field");
        PoolRequest item = PoolRequests.newPoolRequest("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
