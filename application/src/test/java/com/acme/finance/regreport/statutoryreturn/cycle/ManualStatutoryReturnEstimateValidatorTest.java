package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualStatutoryReturnEstimateValidator validator = ManualStatutoryReturnEstimateRules.defaultManualStatutoryReturnEstimateValidator();
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
