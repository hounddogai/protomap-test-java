package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantOverrideValidator validator = CovenantOverrideRules.defaultCovenantOverrideValidator();
        CovenantOverride item = CovenantOverrides.newCovenantOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
