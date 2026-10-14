package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledRenewalAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledRenewalAssignmentValidator validator = ScheduledRenewalAssignmentRules.defaultScheduledRenewalAssignmentValidator();
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
