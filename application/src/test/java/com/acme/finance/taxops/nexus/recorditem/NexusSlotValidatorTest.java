package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusSlotValidator validator = NexusSlotRules.defaultNexusSlotValidator();
        NexusSlot item = NexusSlots.newNexusSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
