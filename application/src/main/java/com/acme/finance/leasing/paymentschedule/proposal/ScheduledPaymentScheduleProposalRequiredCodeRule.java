package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleProposalRequiredCodeRule(
        String message) implements ScheduledPaymentScheduleProposalRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
