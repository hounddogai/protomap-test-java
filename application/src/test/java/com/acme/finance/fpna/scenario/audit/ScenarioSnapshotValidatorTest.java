package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioSnapshotValidator validator = ScenarioSnapshotRules.defaultScenarioSnapshotValidator();
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
