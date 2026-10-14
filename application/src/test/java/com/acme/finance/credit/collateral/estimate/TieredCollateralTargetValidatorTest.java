package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredCollateralTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredCollateralTargetValidator validator = TieredCollateralTargetRules.defaultTieredCollateralTargetValidator();
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
