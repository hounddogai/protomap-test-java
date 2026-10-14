package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleProposalRequiredNameRule(
        String message) implements ScheduledPaymentScheduleProposalRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleProposal item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
