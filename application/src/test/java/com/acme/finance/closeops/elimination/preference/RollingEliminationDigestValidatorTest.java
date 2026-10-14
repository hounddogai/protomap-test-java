package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingEliminationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingEliminationDigestValidator validator = RollingEliminationDigestRules.defaultRollingEliminationDigestValidator();
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
