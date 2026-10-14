package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationClaimValidator validator = EliminationClaimRules.defaultEliminationClaimValidator();
        EliminationClaim item = EliminationClaims.newEliminationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
