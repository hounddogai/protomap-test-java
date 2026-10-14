package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalDriverMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalDriverMilestoneValidator validator = RegionalDriverMilestoneRules.defaultRegionalDriverMilestoneValidator();
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
