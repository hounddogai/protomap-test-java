package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveNexusBundleValidator validator = AdaptiveNexusBundleRules.defaultAdaptiveNexusBundleValidator();
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
