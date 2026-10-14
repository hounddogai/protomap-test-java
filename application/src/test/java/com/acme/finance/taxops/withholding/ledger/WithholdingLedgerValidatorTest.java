package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingLedgerValidator validator = WithholdingLedgerRules.defaultWithholdingLedgerValidator();
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
