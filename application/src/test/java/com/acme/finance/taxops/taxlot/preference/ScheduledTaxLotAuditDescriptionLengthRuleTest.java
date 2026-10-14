package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ScheduledTaxLotAuditDescriptionLengthRule rule = new ScheduledTaxLotAuditDescriptionLengthRule(86400);
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
