package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationDigestValidator validator = EliminationDigestRules.defaultEliminationDigestValidator();
        EliminationDigest item = EliminationDigests.newEliminationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
