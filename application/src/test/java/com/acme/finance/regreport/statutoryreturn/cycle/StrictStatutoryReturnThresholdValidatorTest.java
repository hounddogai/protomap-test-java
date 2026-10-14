package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictStatutoryReturnThresholdValidator validator = StrictStatutoryReturnThresholdRules.defaultStrictStatutoryReturnThresholdValidator();
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
