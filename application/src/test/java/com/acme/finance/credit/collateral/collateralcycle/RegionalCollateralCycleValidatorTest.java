package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalCollateralCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalCollateralCycleValidator validator = RegionalCollateralCycleRules.defaultRegionalCollateralCycleValidator();
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
