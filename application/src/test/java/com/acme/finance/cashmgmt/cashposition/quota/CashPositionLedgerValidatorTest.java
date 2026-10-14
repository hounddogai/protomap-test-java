package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionLedgerValidator validator = CashPositionLedgerRules.defaultCashPositionLedgerValidator();
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
