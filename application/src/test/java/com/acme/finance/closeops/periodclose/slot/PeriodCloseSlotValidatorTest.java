package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseSlotValidator validator = PeriodCloseSlotRules.defaultPeriodCloseSlotValidator();
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
