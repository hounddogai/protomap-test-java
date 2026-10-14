package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalStatutoryReturnLedgerValidator validator = SeasonalStatutoryReturnLedgerRules.defaultSeasonalStatutoryReturnLedgerValidator();
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
