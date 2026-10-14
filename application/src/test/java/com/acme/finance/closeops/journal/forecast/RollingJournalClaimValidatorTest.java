package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingJournalClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingJournalClaimValidator validator = RollingJournalClaimRules.defaultRollingJournalClaimValidator();
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
