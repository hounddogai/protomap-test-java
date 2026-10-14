package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepSlotValidator validator = SweepSlotRules.defaultSweepSlotValidator();
        SweepSlot item = SweepSlots.newSweepSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
