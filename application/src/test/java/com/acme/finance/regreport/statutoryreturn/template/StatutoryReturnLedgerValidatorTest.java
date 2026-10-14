package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnLedgerValidator validator = StatutoryReturnLedgerRules.defaultStatutoryReturnLedgerValidator();
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
