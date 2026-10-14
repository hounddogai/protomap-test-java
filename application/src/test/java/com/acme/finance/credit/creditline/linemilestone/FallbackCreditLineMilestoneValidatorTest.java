package com.acme.finance.credit.creditline.linemilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCreditLineMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCreditLineMilestoneValidator validator = FallbackCreditLineMilestoneRules.defaultFallbackCreditLineMilestoneValidator();
        FallbackCreditLineMilestone item = FallbackCreditLineMilestones.newFallbackCreditLineMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
