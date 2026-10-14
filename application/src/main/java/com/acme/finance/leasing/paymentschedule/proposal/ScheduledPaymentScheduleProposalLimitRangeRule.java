package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPaymentScheduleProposalLimitRangeRule(
        int min,
        int max) implements ScheduledPaymentScheduleProposalRule {
    @Override
    public List<String> check(ScheduledPaymentScheduleProposal item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
