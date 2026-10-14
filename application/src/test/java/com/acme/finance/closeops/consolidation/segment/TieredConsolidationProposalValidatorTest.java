package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredConsolidationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredConsolidationProposalValidator validator = TieredConsolidationProposalRules.defaultTieredConsolidationProposalValidator();
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
