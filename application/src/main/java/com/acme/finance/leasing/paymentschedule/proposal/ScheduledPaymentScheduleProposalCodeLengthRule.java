package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleProposalCodeLengthRule(
        int maxLength) implements ScheduledPaymentScheduleProposalRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
