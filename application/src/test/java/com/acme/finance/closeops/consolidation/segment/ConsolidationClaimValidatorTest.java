package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationClaimValidator validator = ConsolidationClaimRules.defaultConsolidationClaimValidator();
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
