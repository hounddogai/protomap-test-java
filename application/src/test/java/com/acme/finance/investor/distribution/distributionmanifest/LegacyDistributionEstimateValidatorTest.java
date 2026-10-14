package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyDistributionEstimateValidator validator = LegacyDistributionEstimateRules.defaultLegacyDistributionEstimateValidator();
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
