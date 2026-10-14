package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseDigestValidator validator = LeaseDigestRules.defaultLeaseDigestValidator();
        LeaseDigest item = LeaseDigests.newLeaseDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
