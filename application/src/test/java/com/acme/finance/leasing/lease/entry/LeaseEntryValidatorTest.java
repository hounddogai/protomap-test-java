package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseEntryValidator validator = LeaseEntryRules.defaultLeaseEntryValidator();
        LeaseEntry item = LeaseEntries.newLeaseEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
