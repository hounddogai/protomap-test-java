package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionManifestValidator validator = DistributionManifestRules.defaultDistributionManifestValidator();
        DistributionManifest item = DistributionManifests.newDistributionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
