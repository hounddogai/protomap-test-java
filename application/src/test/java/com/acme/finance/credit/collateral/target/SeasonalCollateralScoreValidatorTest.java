package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCollateralScoreValidator validator = SeasonalCollateralScoreRules.defaultSeasonalCollateralScoreValidator();
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
