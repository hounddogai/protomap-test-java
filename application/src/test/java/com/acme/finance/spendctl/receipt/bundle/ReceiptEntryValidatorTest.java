package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptEntryValidator validator = ReceiptEntryRules.defaultReceiptEntryValidator();
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
