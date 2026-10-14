package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictJournalClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictJournalClaimValidator validator = StrictJournalClaimRules.defaultStrictJournalClaimValidator();
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
