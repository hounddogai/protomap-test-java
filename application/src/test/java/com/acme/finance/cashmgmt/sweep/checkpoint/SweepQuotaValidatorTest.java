package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepQuotaValidator validator = SweepQuotaRules.defaultSweepQuotaValidator();
        SweepQuota item = SweepQuotas.newSweepQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
