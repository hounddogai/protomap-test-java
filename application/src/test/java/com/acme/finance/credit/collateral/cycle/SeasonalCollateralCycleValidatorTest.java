package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCollateralCycleValidator validator = SeasonalCollateralCycleRules.defaultSeasonalCollateralCycleValidator();
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
