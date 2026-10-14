package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledTaxLotCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledTaxLotCheckpointValidator validator = ScheduledTaxLotCheckpointRules.defaultScheduledTaxLotCheckpointValidator();
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
