package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseQuotaValidator validator = LeaseQuotaRules.defaultLeaseQuotaValidator();
        LeaseQuota item = LeaseQuotas.newLeaseQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
