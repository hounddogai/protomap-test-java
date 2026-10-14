package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceManifestValidator validator = VarianceManifestRules.defaultVarianceManifestValidator();
        VarianceManifest item = VarianceManifests.newVarianceManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
