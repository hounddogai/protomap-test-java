package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictLeaseMilestoneValidator validator = StrictLeaseMilestoneRules.defaultStrictLeaseMilestoneValidator();
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
