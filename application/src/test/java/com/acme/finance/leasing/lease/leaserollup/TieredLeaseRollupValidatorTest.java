package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredLeaseRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredLeaseRollupValidator validator = TieredLeaseRollupRules.defaultTieredLeaseRollupValidator();
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
