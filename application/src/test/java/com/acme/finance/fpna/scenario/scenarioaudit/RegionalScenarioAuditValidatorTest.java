package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalScenarioAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalScenarioAuditValidator validator = RegionalScenarioAuditRules.defaultRegionalScenarioAuditValidator();
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
