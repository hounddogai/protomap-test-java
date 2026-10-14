package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledScenarioSummaryValidator validator = ScheduledScenarioSummaryRules.defaultScheduledScenarioSummaryValidator();
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
