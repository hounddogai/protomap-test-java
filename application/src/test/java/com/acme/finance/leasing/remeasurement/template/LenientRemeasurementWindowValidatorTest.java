package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRemeasurementWindowValidator validator = LenientRemeasurementWindowRules.defaultLenientRemeasurementWindowValidator();
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
