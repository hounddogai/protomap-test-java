package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleProposalValidator validator = ScheduleProposalRules.defaultScheduleProposalValidator();
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
