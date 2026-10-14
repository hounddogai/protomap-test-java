package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleProposalNotesLengthRule(
        int maxLength) implements ScheduledPaymentScheduleProposalRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleProposal item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
