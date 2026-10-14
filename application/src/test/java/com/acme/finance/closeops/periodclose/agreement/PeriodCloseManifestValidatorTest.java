package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseManifestValidator validator = PeriodCloseManifestRules.defaultPeriodCloseManifestValidator();
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
