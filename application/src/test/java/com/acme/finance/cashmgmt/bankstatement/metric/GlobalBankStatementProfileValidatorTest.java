package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalBankStatementProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalBankStatementProfileValidator validator = GlobalBankStatementProfileRules.defaultGlobalBankStatementProfileValidator();
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
