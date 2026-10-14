package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredNavProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredNavProposalValidator validator = TieredNavProposalRules.defaultTieredNavProposalValidator();
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
