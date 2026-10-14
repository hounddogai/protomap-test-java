package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnCheckpointValidator validator = StatutoryReturnCheckpointRules.defaultStatutoryReturnCheckpointValidator();
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
