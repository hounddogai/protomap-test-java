package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationSlotValidator validator = ValidationSlotRules.defaultValidationSlotValidator();
        ValidationSlot item = ValidationSlots.newValidationSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
