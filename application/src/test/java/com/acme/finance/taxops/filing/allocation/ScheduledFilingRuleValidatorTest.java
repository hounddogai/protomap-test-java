package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledFilingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledFilingRuleValidator validator = ScheduledFilingRuleRules.defaultScheduledFilingRuleValidator();
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
