package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAuditQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StandalonePriceAuditQuantityRangeRule rule = new StandalonePriceAuditQuantityRangeRule(120, 86400);
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
