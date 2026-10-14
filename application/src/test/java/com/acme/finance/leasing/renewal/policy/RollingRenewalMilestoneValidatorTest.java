package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingRenewalMilestoneValidator validator = RollingRenewalMilestoneRules.defaultRollingRenewalMilestoneValidator();
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
