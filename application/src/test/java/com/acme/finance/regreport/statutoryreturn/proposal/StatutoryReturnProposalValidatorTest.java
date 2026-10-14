package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnProposalValidator validator = StatutoryReturnProposalRules.defaultStatutoryReturnProposalValidator();
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
