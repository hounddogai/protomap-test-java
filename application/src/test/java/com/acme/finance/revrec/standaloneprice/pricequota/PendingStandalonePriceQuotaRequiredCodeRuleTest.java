package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingStandalonePriceQuotaRequiredCodeRule rule = new PendingStandalonePriceQuotaRequiredCodeRule("pending standalone price quota needs an entry");
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
