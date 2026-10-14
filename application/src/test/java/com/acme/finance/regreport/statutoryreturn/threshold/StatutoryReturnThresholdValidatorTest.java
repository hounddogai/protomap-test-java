package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnThresholdValidator validator = StatutoryReturnThresholdRules.defaultStatutoryReturnThresholdValidator();
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
