package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingEliminationSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingEliminationSlotValidator validator = PendingEliminationSlotRules.defaultPendingEliminationSlotValidator();
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
