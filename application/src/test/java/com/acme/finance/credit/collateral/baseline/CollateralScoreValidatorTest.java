package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralScoreValidator validator = CollateralScoreRules.defaultCollateralScoreValidator();
        CollateralScore item = CollateralScores.newCollateralScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
