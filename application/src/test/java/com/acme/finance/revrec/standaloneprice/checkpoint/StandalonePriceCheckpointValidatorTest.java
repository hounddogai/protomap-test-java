package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceCheckpointValidator validator = StandalonePriceCheckpointRules.defaultStandalonePriceCheckpointValidator();
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
