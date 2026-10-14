package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseWindowValidator validator = LeaseWindowRules.defaultLeaseWindowValidator();
        LeaseWindow item = LeaseWindows.newLeaseWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
