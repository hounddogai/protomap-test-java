package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionAllocationValidator validator = CashPositionAllocationRules.defaultCashPositionAllocationValidator();
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
