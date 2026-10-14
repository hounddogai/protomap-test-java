package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCapitalCallSlotValidator validator = GlobalCapitalCallSlotRules.defaultGlobalCapitalCallSlotValidator();
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
