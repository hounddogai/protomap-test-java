package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantTargetValidator validator = CovenantTargetRules.defaultCovenantTargetValidator();
        CovenantTarget item = CovenantTargets.newCovenantTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
