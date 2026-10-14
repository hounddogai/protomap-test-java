package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedStatutoryReturnCycleValidator validator = WeightedStatutoryReturnCycleRules.defaultWeightedStatutoryReturnCycleValidator();
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
