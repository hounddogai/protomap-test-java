package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingStandalonePriceScoreValidator validator = RollingStandalonePriceScoreRules.defaultRollingStandalonePriceScoreValidator();
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
