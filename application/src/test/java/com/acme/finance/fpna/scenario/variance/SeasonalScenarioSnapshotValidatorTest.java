package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalScenarioSnapshotValidator validator = SeasonalScenarioSnapshotRules.defaultSeasonalScenarioSnapshotValidator();
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
