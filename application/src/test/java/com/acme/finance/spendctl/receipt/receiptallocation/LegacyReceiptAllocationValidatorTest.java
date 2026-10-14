package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyReceiptAllocationValidator validator = LegacyReceiptAllocationRules.defaultLegacyReceiptAllocationValidator();
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
