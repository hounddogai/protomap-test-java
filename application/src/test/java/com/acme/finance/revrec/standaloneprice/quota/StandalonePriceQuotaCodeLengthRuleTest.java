package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceQuotaCodeLengthRule rule = new StandalonePriceQuotaCodeLengthRule(16);
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
