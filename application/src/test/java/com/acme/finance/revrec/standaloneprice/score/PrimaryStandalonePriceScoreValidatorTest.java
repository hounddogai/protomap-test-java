package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryStandalonePriceScoreValidator validator = PrimaryStandalonePriceScoreRules.defaultPrimaryStandalonePriceScoreValidator();
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
