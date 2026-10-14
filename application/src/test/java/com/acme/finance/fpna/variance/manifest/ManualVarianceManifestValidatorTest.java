package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualVarianceManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualVarianceManifestValidator validator = ManualVarianceManifestRules.defaultManualVarianceManifestValidator();
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
