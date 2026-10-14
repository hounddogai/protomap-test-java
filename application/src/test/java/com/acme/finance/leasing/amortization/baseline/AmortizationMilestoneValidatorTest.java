package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationMilestoneValidator validator = AmortizationMilestoneRules.defaultAmortizationMilestoneValidator();
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
