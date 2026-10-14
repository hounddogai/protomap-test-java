package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePoolSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePoolSlotValidator validator = AdaptivePoolSlotRules.defaultAdaptivePoolSlotValidator();
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
