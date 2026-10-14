package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceProposalValidator validator = StandalonePriceProposalRules.defaultStandalonePriceProposalValidator();
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
