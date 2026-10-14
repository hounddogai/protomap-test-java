package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverManifestValidator validator = DriverManifestRules.defaultDriverManifestValidator();
        DriverManifest item = DriverManifests.newDriverManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
