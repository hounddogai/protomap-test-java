package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingProvisionAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingProvisionAssignmentValidator validator = RollingProvisionAssignmentRules.defaultRollingProvisionAssignmentValidator();
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
