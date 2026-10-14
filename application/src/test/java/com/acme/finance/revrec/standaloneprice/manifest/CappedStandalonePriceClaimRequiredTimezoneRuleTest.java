package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceClaimRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        CappedStandalonePriceClaimRequiredTimezoneRule rule = new CappedStandalonePriceClaimRequiredTimezoneRule("capped standalone price claim needs a value");
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
