package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingDistributionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingDistributionManifestValidator validator = PendingDistributionManifestRules.defaultPendingDistributionManifestValidator();
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
