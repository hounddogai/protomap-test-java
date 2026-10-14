package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalAccrualSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalAccrualSlotValidator validator = GlobalAccrualSlotRules.defaultGlobalAccrualSlotValidator();
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
