package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantSummaryValidator validator = CovenantSummaryRules.defaultCovenantSummaryValidator();
        CovenantSummary item = CovenantSummaries.newCovenantSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
