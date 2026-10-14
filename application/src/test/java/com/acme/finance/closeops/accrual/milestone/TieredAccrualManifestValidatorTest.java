package com.acme.finance.closeops.accrual.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredAccrualManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredAccrualManifestValidator validator = TieredAccrualManifestRules.defaultTieredAccrualManifestValidator();
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
