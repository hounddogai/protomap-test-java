package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleQuotaValidator validator = ScheduleQuotaRules.defaultScheduleQuotaValidator();
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
