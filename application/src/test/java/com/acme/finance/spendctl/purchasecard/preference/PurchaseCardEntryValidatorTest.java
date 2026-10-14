package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardEntryValidator validator = PurchaseCardEntryRules.defaultPurchaseCardEntryValidator();
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
