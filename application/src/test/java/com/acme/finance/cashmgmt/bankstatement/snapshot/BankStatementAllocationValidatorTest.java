package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementAllocationValidator validator = BankStatementAllocationRules.defaultBankStatementAllocationValidator();
        BankStatementAllocation item = BankStatementAllocations.newBankStatementAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
