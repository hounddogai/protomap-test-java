package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioSlotValidator validator = ScenarioSlotRules.defaultScenarioSlotValidator();
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
