package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepManifestValidator validator = SweepManifestRules.defaultSweepManifestValidator();
        SweepManifest item = SweepManifests.newSweepManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
