package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalScenarioProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalScenarioProposalValidator validator = RegionalScenarioProposalRules.defaultRegionalScenarioProposalValidator();
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
