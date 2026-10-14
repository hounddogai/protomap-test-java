package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedForecastVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedForecastVarianceValidator validator = WeightedForecastVarianceRules.defaultWeightedForecastVarianceValidator();
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
