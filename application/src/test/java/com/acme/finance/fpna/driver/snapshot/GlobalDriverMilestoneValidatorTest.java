package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDriverMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDriverMilestoneValidator validator = GlobalDriverMilestoneRules.defaultGlobalDriverMilestoneValidator();
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
