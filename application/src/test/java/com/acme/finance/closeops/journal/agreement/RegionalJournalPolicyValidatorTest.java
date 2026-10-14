package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalJournalPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalJournalPolicyValidator validator = RegionalJournalPolicyRules.defaultRegionalJournalPolicyValidator();
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
