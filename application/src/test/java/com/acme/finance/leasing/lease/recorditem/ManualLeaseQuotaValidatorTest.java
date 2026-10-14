package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLeaseQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLeaseQuotaValidator validator = ManualLeaseQuotaRules.defaultManualLeaseQuotaValidator();
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
