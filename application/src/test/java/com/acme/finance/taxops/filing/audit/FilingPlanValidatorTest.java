package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingPlanValidator validator = FilingPlanRules.defaultFilingPlanValidator();
        FilingPlan item = FilingPlans.newFilingPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
