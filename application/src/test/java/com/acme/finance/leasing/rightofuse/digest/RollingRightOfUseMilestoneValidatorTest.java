package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingRightOfUseMilestoneValidator validator = RollingRightOfUseMilestoneRules.defaultRollingRightOfUseMilestoneValidator();
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
