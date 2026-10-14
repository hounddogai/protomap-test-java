package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAuditTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StandalonePriceAuditTitleLengthRule rule = new StandalonePriceAuditTitleLengthRule(80);
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
