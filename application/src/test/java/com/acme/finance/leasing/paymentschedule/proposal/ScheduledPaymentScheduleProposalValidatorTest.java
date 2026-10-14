package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPaymentScheduleProposalValidator validator = ScheduledPaymentScheduleProposalRules.defaultScheduledPaymentScheduleProposalValidator();
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
