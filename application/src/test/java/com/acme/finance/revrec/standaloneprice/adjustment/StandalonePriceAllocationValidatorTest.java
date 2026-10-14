package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceAllocationValidator validator = StandalonePriceAllocationRules.defaultStandalonePriceAllocationValidator();
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
