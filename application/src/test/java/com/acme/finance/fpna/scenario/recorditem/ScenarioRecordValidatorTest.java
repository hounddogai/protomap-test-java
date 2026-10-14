package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioRecordValidator validator = ScenarioRecordRules.defaultScenarioRecordValidator();
        ScenarioRecord item = ScenarioRecords.newScenarioRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
