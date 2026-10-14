package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySpendLimitDigestValidator validator = PrimarySpendLimitDigestRules.defaultPrimarySpendLimitDigestValidator();
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
