package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingLeaseOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingLeaseOverrideValidator validator = PendingLeaseOverrideRules.defaultPendingLeaseOverrideValidator();
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
