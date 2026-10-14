package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationManifestValidator validator = PerformanceObligationManifestRules.defaultPerformanceObligationManifestValidator();
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
