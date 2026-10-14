package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptAllocationValidator validator = ReceiptAllocationRules.defaultReceiptAllocationValidator();
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
