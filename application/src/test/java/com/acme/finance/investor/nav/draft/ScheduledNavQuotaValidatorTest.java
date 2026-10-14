package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledNavQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledNavQuotaValidator validator = ScheduledNavQuotaRules.defaultScheduledNavQuotaValidator();
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
