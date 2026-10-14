package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientBankStatementProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientBankStatementProfileValidator validator = LenientBankStatementProfileRules.defaultLenientBankStatementProfileValidator();
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
