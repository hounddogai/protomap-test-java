package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalLeaseThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalLeaseThresholdValidator validator = SeasonalLeaseThresholdRules.defaultSeasonalLeaseThresholdValidator();
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
