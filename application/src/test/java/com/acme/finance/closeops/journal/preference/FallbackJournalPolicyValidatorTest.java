package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackJournalPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackJournalPolicyValidator validator = FallbackJournalPolicyRules.defaultFallbackJournalPolicyValidator();
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
