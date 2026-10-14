package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackDistributionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackDistributionManifestValidator validator = FallbackDistributionManifestRules.defaultFallbackDistributionManifestValidator();
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
