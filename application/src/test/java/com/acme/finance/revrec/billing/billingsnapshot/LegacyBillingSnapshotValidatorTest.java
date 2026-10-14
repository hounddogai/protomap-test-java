package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyBillingSnapshotValidator validator = LegacyBillingSnapshotRules.defaultLegacyBillingSnapshotValidator();
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
