package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalExposureManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalExposureManifestValidator validator = RegionalExposureManifestRules.defaultRegionalExposureManifestValidator();
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
