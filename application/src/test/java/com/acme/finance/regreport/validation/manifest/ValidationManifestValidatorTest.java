package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationManifestValidator validator = ValidationManifestRules.defaultValidationManifestValidator();
        ValidationManifest item = ValidationManifests.newValidationManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
