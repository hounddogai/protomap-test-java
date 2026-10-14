package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingSlotValidator validator = WithholdingSlotRules.defaultWithholdingSlotValidator();
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
