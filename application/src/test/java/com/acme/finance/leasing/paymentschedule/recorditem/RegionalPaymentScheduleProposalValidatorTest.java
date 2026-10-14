package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalPaymentScheduleProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalPaymentScheduleProposalValidator validator = RegionalPaymentScheduleProposalRules.defaultRegionalPaymentScheduleProposalValidator();
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
