package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAuditVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        StandalonePriceAuditVersionRangeRule rule = new StandalonePriceAuditVersionRangeRule(120, 255);
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
