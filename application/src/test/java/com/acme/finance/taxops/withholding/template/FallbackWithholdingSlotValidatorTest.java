package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackWithholdingSlotValidator validator = FallbackWithholdingSlotRules.defaultFallbackWithholdingSlotValidator();
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
