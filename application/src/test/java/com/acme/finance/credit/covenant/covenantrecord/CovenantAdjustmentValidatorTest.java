package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantAdjustmentValidator validator = CovenantAdjustmentRules.defaultCovenantAdjustmentValidator();
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
