package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastVariancePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        WeightedForecastVariancePrincipalRangeRule rule = new WeightedForecastVariancePrincipalRangeRule(4.3, 4059.3);
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("x", "y");
        item.setPrincipal(4060.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
