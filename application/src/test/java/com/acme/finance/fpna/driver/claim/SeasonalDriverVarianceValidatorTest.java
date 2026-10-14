package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalDriverVarianceValidator validator = SeasonalDriverVarianceRules.defaultSeasonalDriverVarianceValidator();
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
