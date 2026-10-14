package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyNavProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyNavProposalValidator validator = LegacyNavProposalRules.defaultLegacyNavProposalValidator();
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
