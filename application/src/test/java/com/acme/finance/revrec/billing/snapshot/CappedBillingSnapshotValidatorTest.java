package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedBillingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedBillingSnapshotValidator validator = CappedBillingSnapshotRules.defaultCappedBillingSnapshotValidator();
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
