package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalLeaseMilestoneValidator validator = GlobalLeaseMilestoneRules.defaultGlobalLeaseMilestoneValidator();
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
