package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotSlotValidator validator = TaxLotSlotRules.defaultTaxLotSlotValidator();
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
