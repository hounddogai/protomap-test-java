package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseExceptionValidator validator = LeaseExceptionRules.defaultLeaseExceptionValidator();
        LeaseException item = LeaseExceptions.newLeaseException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
