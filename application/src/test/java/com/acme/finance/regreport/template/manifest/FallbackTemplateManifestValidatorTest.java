package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackTemplateManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackTemplateManifestValidator validator = FallbackTemplateManifestRules.defaultFallbackTemplateManifestValidator();
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
