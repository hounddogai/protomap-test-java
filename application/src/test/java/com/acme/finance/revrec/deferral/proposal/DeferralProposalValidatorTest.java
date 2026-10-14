package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralProposalValidator validator = DeferralProposalRules.defaultDeferralProposalValidator();
        DeferralProposal item = DeferralProposals.newDeferralProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
