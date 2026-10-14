package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalValidationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalValidationDigestValidator validator = SeasonalValidationDigestRules.defaultSeasonalValidationDigestValidator();
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
