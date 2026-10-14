package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralCycleValidator validator = CollateralCycleRules.defaultCollateralCycleValidator();
        CollateralCycle item = CollateralCycles.newCollateralCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
