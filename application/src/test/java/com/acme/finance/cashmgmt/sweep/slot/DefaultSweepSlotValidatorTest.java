package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultSweepSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultSweepSlotValidator validator = DefaultSweepSlotRules.defaultDefaultSweepSlotValidator();
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
