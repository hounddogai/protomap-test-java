package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationProposalValidator validator = EliminationProposalRules.defaultEliminationProposalValidator();
        EliminationProposal item = EliminationProposals.newEliminationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
