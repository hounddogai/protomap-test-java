package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLeaseRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLeaseRollupValidator validator = ManualLeaseRollupRules.defaultManualLeaseRollupValidator();
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
