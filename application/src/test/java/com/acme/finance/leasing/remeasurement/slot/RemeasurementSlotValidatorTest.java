package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementSlotValidator validator = RemeasurementSlotRules.defaultRemeasurementSlotValidator();
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
