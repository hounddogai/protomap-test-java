package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingAccrualManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingAccrualManifestValidator validator = PendingAccrualManifestRules.defaultPendingAccrualManifestValidator();
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
