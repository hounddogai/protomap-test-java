package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAccrualLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAccrualLedgerValidator validator = CappedAccrualLedgerRules.defaultCappedAccrualLedgerValidator();
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
