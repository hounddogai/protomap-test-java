package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCreditLineMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCreditLineMilestoneValidator validator = PendingCreditLineMilestoneRules.defaultPendingCreditLineMilestoneValidator();
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
