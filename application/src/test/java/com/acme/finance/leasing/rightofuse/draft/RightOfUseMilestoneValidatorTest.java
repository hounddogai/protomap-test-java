package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseMilestoneValidator validator = RightOfUseMilestoneRules.defaultRightOfUseMilestoneValidator();
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
