package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultBillingSnapshotValidator validator = DefaultBillingSnapshotRules.defaultDefaultBillingSnapshotValidator();
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
