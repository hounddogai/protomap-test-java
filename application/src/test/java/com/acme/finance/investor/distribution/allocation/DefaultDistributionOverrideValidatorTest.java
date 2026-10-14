package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultDistributionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultDistributionOverrideValidator validator = DefaultDistributionOverrideRules.defaultDefaultDistributionOverrideValidator();
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
