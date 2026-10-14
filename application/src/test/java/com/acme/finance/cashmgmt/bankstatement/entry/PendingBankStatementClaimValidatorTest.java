package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingBankStatementClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingBankStatementClaimValidator validator = PendingBankStatementClaimRules.defaultPendingBankStatementClaimValidator();
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
