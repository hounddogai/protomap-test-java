package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        ScheduledTaxLotAuditThresholdRangeRule rule = new ScheduledTaxLotAuditThresholdRangeRule(8.3, 1327.4);
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("x", "y");
        item.setThreshold(1328.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
