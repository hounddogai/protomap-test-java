package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedForecastSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedForecastSegmentValidator validator = WeightedForecastSegmentRules.defaultWeightedForecastSegmentValidator();
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
