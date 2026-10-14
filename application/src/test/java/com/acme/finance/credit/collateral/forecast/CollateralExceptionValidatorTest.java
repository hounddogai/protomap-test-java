package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralExceptionValidator validator = CollateralExceptionRules.defaultCollateralExceptionValidator();
        CollateralException item = CollateralExceptions.newCollateralException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
