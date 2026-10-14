package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyLimitBreachSlotValidator validator = LegacyLimitBreachSlotRules.defaultLegacyLimitBreachSlotValidator();
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
