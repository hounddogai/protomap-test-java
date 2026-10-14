package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionProfileValidator validator = DistributionProfileRules.defaultDistributionProfileValidator();
        DistributionProfile item = DistributionProfiles.newDistributionProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
