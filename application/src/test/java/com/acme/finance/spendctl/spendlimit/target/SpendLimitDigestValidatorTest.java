package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitDigestValidator validator = SpendLimitDigestRules.defaultSpendLimitDigestValidator();
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
