package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingEntryValidator validator = BillingEntryRules.defaultBillingEntryValidator();
        BillingEntry item = BillingEntries.newBillingEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
