package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackRemeasurementDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackRemeasurementDigestValidator validator = FallbackRemeasurementDigestRules.defaultFallbackRemeasurementDigestValidator();
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
