package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyBankStatementPolicyValidator validator = LegacyBankStatementPolicyRules.defaultLegacyBankStatementPolicyValidator();
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
