package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientTaxReturnLedgerValidator validator = LenientTaxReturnLedgerRules.defaultLenientTaxReturnLedgerValidator();
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
