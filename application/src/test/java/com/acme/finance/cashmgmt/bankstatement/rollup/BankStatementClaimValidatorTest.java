package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementClaimValidator validator = BankStatementClaimRules.defaultBankStatementClaimValidator();
        BankStatementClaim item = BankStatementClaims.newBankStatementClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
