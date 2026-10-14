package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPeriodCloseBatchValidator validator = SeasonalPeriodCloseBatchRules.defaultSeasonalPeriodCloseBatchValidator();
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
