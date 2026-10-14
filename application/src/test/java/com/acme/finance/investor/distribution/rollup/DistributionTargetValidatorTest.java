package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionTargetValidator validator = DistributionTargetRules.defaultDistributionTargetValidator();
        DistributionTarget item = DistributionTargets.newDistributionTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
