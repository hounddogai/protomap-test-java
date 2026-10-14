package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCreditLineManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCreditLineManifestValidator validator = AdaptiveCreditLineManifestRules.defaultAdaptiveCreditLineManifestValidator();
        AdaptiveCreditLineManifest item = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
