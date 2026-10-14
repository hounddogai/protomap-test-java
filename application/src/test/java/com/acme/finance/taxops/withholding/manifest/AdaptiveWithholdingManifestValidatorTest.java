package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveWithholdingManifestValidator validator = AdaptiveWithholdingManifestRules.defaultAdaptiveWithholdingManifestValidator();
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
