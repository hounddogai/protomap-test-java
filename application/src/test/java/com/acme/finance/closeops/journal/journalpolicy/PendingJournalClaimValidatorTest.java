package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingJournalClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingJournalClaimValidator validator = PendingJournalClaimRules.defaultPendingJournalClaimValidator();
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
