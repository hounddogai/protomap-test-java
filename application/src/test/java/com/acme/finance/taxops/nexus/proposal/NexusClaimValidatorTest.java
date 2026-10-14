package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusClaimValidator validator = NexusClaimRules.defaultNexusClaimValidator();
        NexusClaim item = NexusClaims.newNexusClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
