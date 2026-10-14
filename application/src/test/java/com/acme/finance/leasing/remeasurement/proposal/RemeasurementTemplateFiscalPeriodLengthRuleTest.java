package com.acme.finance.leasing.remeasurement.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementTemplateFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        RemeasurementTemplateFiscalPeriodLengthRule rule = new RemeasurementTemplateFiscalPeriodLengthRule(80);
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
