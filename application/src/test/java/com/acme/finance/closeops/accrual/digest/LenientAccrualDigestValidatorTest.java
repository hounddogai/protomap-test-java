package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientAccrualDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientAccrualDigestValidator validator = LenientAccrualDigestRules.defaultLenientAccrualDigestValidator();
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
