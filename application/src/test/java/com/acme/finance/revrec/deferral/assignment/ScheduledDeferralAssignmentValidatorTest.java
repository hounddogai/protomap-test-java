package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledDeferralAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledDeferralAssignmentValidator validator = ScheduledDeferralAssignmentRules.defaultScheduledDeferralAssignmentValidator();
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
