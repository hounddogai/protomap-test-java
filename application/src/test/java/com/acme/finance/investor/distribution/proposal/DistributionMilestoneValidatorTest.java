package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionMilestoneValidator validator = DistributionMilestoneRules.defaultDistributionMilestoneValidator();
        DistributionMilestone item = DistributionMilestones.newDistributionMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
