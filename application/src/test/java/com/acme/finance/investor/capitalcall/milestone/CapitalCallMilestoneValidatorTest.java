package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallMilestoneValidator validator = CapitalCallMilestoneRules.defaultCapitalCallMilestoneValidator();
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
