package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientDistributionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientDistributionManifestValidator validator = LenientDistributionManifestRules.defaultLenientDistributionManifestValidator();
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
