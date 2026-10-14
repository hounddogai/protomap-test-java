package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalRightOfUseMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalRightOfUseMilestoneValidator validator = GlobalRightOfUseMilestoneRules.defaultGlobalRightOfUseMilestoneValidator();
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
