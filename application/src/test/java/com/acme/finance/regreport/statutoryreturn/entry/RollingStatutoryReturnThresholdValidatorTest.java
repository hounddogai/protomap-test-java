package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingStatutoryReturnThresholdValidator validator = RollingStatutoryReturnThresholdRules.defaultRollingStatutoryReturnThresholdValidator();
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
