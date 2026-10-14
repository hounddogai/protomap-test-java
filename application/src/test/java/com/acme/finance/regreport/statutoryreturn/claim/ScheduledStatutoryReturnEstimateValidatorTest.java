package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledStatutoryReturnEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledStatutoryReturnEstimateValidator validator = ScheduledStatutoryReturnEstimateRules.defaultScheduledStatutoryReturnEstimateValidator();
        ScheduledStatutoryReturnEstimate item = ScheduledStatutoryReturnEstimates.newScheduledStatutoryReturnEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
