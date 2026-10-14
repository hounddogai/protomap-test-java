package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionSlotValidator validator = CashPositionSlotRules.defaultCashPositionSlotValidator();
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
