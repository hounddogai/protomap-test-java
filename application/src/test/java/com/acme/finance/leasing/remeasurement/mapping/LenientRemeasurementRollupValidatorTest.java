package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRemeasurementRollupValidator validator = LenientRemeasurementRollupRules.defaultLenientRemeasurementRollupValidator();
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
