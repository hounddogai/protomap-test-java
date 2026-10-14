package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCashPositionQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyCashPositionQuotaNameLengthRule rule = new LegacyCashPositionQuotaNameLengthRule(1000);
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
