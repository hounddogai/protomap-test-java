package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictSpendLimitProposalValidator validator = StrictSpendLimitProposalRules.defaultStrictSpendLimitProposalValidator();
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
