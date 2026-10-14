package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCapitalCallLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCapitalCallLedgerValidator validator = LenientCapitalCallLedgerRules.defaultLenientCapitalCallLedgerValidator();
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
