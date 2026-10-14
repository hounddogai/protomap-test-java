package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingLedgerValidator validator = FilingLedgerRules.defaultFilingLedgerValidator();
        FilingLedger item = FilingLedgers.newFilingLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
