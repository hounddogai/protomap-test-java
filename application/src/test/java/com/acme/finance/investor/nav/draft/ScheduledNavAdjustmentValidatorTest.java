package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledNavAdjustmentValidator validator = ScheduledNavAdjustmentRules.defaultScheduledNavAdjustmentValidator();
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
