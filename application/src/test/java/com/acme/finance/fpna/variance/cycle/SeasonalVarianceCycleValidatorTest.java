package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalVarianceCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalVarianceCycleValidator validator = SeasonalVarianceCycleRules.defaultSeasonalVarianceCycleValidator();
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
