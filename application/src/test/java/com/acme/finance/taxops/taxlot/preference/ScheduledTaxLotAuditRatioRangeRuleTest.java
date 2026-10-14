package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ScheduledTaxLotAuditRatioRangeRule rule = new ScheduledTaxLotAuditRatioRangeRule(9.3, 4741.8);
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("x", "y");
        item.setRatio(4743.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
