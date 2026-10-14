package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionForecastRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ManualPlanVersionForecastRequiredLedgerCodeRule rule = new ManualPlanVersionForecastRequiredLedgerCodeRule("manual plan version forecast needs a value");
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
