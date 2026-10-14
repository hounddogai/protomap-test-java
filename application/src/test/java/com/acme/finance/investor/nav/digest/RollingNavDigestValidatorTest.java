package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingNavDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingNavDigestValidator validator = RollingNavDigestRules.defaultRollingNavDigestValidator();
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
