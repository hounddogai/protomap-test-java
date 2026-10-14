package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleProposalRequiredCodeRule(String message) implements PaymentScheduleProposalRule {
    @Override
    public List<String> check(PaymentScheduleProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
