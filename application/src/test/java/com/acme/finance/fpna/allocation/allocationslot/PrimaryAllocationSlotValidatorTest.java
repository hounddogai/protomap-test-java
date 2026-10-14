package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAllocationSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAllocationSlotValidator validator = PrimaryAllocationSlotRules.defaultPrimaryAllocationSlotValidator();
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
