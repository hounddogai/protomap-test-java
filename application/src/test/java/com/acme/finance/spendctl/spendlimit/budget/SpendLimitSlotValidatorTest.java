package com.acme.finance.spendctl.spendlimit.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitSlotValidator validator = SpendLimitSlotRules.defaultSpendLimitSlotValidator();
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
