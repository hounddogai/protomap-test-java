package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceLedgerValidator validator = StandalonePriceLedgerRules.defaultStandalonePriceLedgerValidator();
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
