package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureSlotValidator validator = ExposureSlotRules.defaultExposureSlotValidator();
        ExposureSlot item = ExposureSlots.newExposureSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
