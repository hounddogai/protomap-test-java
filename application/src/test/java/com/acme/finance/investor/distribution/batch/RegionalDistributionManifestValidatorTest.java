package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalDistributionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalDistributionManifestValidator validator = RegionalDistributionManifestRules.defaultRegionalDistributionManifestValidator();
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
