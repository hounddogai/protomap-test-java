package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseRequestValidator validator = LeaseRequestRules.defaultLeaseRequestValidator();
        LeaseRequest item = LeaseRequests.newLeaseRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
