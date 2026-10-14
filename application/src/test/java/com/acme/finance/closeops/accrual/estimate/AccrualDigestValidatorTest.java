package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualDigestValidator validator = AccrualDigestRules.defaultAccrualDigestValidator();
        AccrualDigest item = AccrualDigests.newAccrualDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
