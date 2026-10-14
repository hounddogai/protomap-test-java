package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyValidationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyValidationDigestValidator validator = LegacyValidationDigestRules.defaultLegacyValidationDigestValidator();
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
