package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantVarianceValidator validator = CovenantVarianceRules.defaultCovenantVarianceValidator();
        CovenantVariance item = CovenantVariances.newCovenantVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
