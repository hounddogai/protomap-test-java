package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAuditInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RemeasurementAuditInterestRateRangeRule rule = new RemeasurementAuditInterestRateRangeRule(9.9, 161.6);
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("x", "y");
        item.setInterestRate(163.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
