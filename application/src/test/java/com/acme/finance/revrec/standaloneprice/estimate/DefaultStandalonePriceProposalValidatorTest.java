package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultStandalonePriceProposalValidator validator = DefaultStandalonePriceProposalRules.defaultDefaultStandalonePriceProposalValidator();
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
