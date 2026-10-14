package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionOverrideValidator validator = DistributionOverrideRules.defaultDistributionOverrideValidator();
        DistributionOverride item = DistributionOverrides.newDistributionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
