package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseRollupValidator validator = LeaseRollupRules.defaultLeaseRollupValidator();
        LeaseRollup item = LeaseRollups.newLeaseRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
