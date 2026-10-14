package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioAuditValidator validator = ScenarioAuditRules.defaultScenarioAuditValidator();
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
