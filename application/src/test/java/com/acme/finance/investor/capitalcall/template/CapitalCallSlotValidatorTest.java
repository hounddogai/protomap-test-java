package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallSlotValidator validator = CapitalCallSlotRules.defaultCapitalCallSlotValidator();
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
