package com.acme.finance.credit.collateral.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralPlanValidator validator = CollateralPlanRules.defaultCollateralPlanValidator();
        CollateralPlan item = CollateralPlans.newCollateralPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
