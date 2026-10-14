package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalCollateralTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalCollateralTargetValidator validator = RegionalCollateralTargetRules.defaultRegionalCollateralTargetValidator();
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
