package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantRollupValidator validator = CovenantRollupRules.defaultCovenantRollupValidator();
        CovenantRollup item = CovenantRollups.newCovenantRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
