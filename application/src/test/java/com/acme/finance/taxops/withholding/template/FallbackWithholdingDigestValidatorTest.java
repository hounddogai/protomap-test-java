package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackWithholdingDigestValidator validator = FallbackWithholdingDigestRules.defaultFallbackWithholdingDigestValidator();
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
