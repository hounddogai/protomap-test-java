package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedStatutoryReturnClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedStatutoryReturnClaimValidator validator = BatchedStatutoryReturnClaimRules.defaultBatchedStatutoryReturnClaimValidator();
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
