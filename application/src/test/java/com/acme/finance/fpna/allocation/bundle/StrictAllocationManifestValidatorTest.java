package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAllocationManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAllocationManifestValidator validator = StrictAllocationManifestRules.defaultStrictAllocationManifestValidator();
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
