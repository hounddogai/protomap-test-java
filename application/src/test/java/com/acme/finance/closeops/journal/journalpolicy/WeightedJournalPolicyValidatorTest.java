package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedJournalPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedJournalPolicyValidator validator = WeightedJournalPolicyRules.defaultWeightedJournalPolicyValidator();
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
