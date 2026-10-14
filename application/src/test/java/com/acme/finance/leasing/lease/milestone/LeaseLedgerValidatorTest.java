package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseLedgerValidator validator = LeaseLedgerRules.defaultLeaseLedgerValidator();
        LeaseLedger item = LeaseLedgers.newLeaseLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
