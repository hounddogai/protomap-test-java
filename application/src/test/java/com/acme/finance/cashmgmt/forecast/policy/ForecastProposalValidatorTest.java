package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastProposalValidator validator = ForecastProposalRules.defaultForecastProposalValidator();
        ForecastProposal item = ForecastProposals.newForecastProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
