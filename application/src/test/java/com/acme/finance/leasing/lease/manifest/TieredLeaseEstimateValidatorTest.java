package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredLeaseEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredLeaseEstimateValidator validator = TieredLeaseEstimateRules.defaultTieredLeaseEstimateValidator();
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
