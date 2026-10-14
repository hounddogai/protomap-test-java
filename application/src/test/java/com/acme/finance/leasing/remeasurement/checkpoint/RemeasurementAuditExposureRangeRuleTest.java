package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAuditExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RemeasurementAuditExposureRangeRule rule = new RemeasurementAuditExposureRangeRule(8.2, 2857.1);
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("x", "y");
        item.setExposure(2858.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
