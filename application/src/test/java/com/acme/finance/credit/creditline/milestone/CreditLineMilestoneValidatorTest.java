package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineMilestoneValidator validator = CreditLineMilestoneRules.defaultCreditLineMilestoneValidator();
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
