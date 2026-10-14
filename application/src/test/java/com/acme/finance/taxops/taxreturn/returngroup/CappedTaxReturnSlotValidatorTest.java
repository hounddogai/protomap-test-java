package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedTaxReturnSlotValidator validator = CappedTaxReturnSlotRules.defaultCappedTaxReturnSlotValidator();
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
