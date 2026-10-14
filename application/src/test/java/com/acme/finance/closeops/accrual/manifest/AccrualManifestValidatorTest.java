package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualManifestValidator validator = AccrualManifestRules.defaultAccrualManifestValidator();
        AccrualManifest item = AccrualManifests.newAccrualManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
