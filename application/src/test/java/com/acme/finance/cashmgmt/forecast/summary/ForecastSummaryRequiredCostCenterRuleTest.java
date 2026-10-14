package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastSummaryRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ForecastSummaryRequiredCostCenterRule rule = new ForecastSummaryRequiredCostCenterRule("forecast summary needs a value");
        ForecastSummary item = ForecastSummaries.newForecastSummary("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
