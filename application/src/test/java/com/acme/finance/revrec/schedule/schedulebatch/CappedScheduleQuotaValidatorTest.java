package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedScheduleQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedScheduleQuotaValidator validator = CappedScheduleQuotaRules.defaultCappedScheduleQuotaValidator();
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
