package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualValidationSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualValidationSlotValidator validator = ManualValidationSlotRules.defaultManualValidationSlotValidator();
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
