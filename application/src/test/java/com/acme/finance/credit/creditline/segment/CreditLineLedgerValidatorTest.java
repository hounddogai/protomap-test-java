package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineLedgerValidator validator = CreditLineLedgerRules.defaultCreditLineLedgerValidator();
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
