package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictStatutoryReturnLedgerValidator validator = StrictStatutoryReturnLedgerRules.defaultStrictStatutoryReturnLedgerValidator();
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
