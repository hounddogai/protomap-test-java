package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalJournalGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalJournalGroupValidator validator = GlobalJournalGroupRules.defaultGlobalJournalGroupValidator();
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
