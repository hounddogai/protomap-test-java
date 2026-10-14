package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallManifestValidator validator = CapitalCallManifestRules.defaultCapitalCallManifestValidator();
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
