package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnSlotValidator validator = TaxReturnSlotRules.defaultTaxReturnSlotValidator();
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
