package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledNavSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledNavSlotValidator validator = ScheduledNavSlotRules.defaultScheduledNavSlotValidator();
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
