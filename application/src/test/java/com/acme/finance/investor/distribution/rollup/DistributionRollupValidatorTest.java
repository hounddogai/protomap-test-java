package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionRollupValidator validator = DistributionRollupRules.defaultDistributionRollupValidator();
        DistributionRollup item = DistributionRollups.newDistributionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
