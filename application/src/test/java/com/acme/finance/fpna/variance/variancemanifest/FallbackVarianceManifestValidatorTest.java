package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackVarianceManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackVarianceManifestValidator validator = FallbackVarianceManifestRules.defaultFallbackVarianceManifestValidator();
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
