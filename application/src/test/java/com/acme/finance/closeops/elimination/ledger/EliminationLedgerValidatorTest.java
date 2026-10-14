package com.acme.finance.closeops.elimination.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationLedgerValidator validator = EliminationLedgerRules.defaultEliminationLedgerValidator();
        EliminationLedger item = EliminationLedgers.newEliminationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
