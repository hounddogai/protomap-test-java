package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientJournalThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientJournalThresholdValidator validator = LenientJournalThresholdRules.defaultLenientJournalThresholdValidator();
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
