package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingStandalonePriceQuotaRequiredLabelRule rule = new PendingStandalonePriceQuotaRequiredLabelRule("pending standalone price quota needs an entry");
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
