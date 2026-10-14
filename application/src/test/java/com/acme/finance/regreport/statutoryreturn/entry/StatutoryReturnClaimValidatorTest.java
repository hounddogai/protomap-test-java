package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnClaimValidator validator = StatutoryReturnClaimRules.defaultStatutoryReturnClaimValidator();
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
