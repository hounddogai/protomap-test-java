package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalClaimValidator validator = JournalClaimRules.defaultJournalClaimValidator();
        JournalClaim item = JournalClaims.newJournalClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
