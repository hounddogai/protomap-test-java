package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCashPositionQuotaCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        LegacyCashPositionQuotaCountryLengthRule rule = new LegacyCashPositionQuotaCountryLengthRule(80);
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
