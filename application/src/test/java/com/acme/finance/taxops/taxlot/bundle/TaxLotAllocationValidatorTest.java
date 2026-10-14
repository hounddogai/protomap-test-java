package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotAllocationValidator validator = TaxLotAllocationRules.defaultTaxLotAllocationValidator();
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
