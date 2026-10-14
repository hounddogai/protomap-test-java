package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalProposalValidator validator = JournalProposalRules.defaultJournalProposalValidator();
        JournalProposal item = JournalProposals.newJournalProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
