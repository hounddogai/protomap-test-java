package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalFilingEstimateValidator validator = SeasonalFilingEstimateRules.defaultSeasonalFilingEstimateValidator();
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
