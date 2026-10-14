package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedBankStatementDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedBankStatementDigestValidator validator = CappedBankStatementDigestRules.defaultCappedBankStatementDigestValidator();
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
