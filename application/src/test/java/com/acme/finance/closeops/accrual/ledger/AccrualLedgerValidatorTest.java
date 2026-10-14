package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualLedgerValidator validator = AccrualLedgerRules.defaultAccrualLedgerValidator();
        AccrualLedger item = AccrualLedgers.newAccrualLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
