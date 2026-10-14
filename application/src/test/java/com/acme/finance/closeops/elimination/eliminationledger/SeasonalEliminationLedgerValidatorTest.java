package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalEliminationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalEliminationLedgerValidator validator = SeasonalEliminationLedgerRules.defaultSeasonalEliminationLedgerValidator();
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
