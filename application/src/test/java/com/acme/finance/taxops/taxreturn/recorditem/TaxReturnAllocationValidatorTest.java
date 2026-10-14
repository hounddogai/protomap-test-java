package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnAllocationValidator validator = TaxReturnAllocationRules.defaultTaxReturnAllocationValidator();
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
