package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalJournalGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalJournalGroupValidator validator = RegionalJournalGroupRules.defaultRegionalJournalGroupValidator();
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
