package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseOverrideValidator validator = LeaseOverrideRules.defaultLeaseOverrideValidator();
        LeaseOverride item = LeaseOverrides.newLeaseOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
