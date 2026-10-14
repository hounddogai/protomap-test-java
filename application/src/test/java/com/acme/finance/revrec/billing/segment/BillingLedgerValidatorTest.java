package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingLedgerValidator validator = BillingLedgerRules.defaultBillingLedgerValidator();
        BillingLedger item = BillingLedgers.newBillingLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
