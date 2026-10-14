package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCashPositionQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyCashPositionQuotaRequiredCodeRule rule = new LegacyCashPositionQuotaRequiredCodeRule("legacy cash position quota needs an entry");
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
