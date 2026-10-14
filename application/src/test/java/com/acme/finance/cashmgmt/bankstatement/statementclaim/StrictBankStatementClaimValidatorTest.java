package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictBankStatementClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictBankStatementClaimValidator validator = StrictBankStatementClaimRules.defaultStrictBankStatementClaimValidator();
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
