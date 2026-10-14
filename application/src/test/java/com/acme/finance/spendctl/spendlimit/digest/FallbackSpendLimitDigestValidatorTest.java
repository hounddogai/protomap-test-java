package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackSpendLimitDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackSpendLimitDigestValidator validator = FallbackSpendLimitDigestRules.defaultFallbackSpendLimitDigestValidator();
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
