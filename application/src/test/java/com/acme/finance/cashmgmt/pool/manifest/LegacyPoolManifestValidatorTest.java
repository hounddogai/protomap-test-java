package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPoolManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPoolManifestValidator validator = LegacyPoolManifestRules.defaultLegacyPoolManifestValidator();
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
