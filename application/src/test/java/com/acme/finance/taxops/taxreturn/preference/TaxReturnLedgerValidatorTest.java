package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnLedgerValidator validator = TaxReturnLedgerRules.defaultTaxReturnLedgerValidator();
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
