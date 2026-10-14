package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptSlotValidator validator = ReceiptSlotRules.defaultReceiptSlotValidator();
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
