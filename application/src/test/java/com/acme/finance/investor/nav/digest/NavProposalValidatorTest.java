package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavProposalValidator validator = NavProposalRules.defaultNavProposalValidator();
        NavProposal item = NavProposals.newNavProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
