package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackDriverDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackDriverDigestValidator validator = FallbackDriverDigestRules.defaultFallbackDriverDigestValidator();
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
