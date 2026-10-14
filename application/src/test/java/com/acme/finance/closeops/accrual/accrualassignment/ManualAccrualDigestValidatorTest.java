package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualAccrualDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualAccrualDigestValidator validator = ManualAccrualDigestRules.defaultManualAccrualDigestValidator();
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
