package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleProposalCodeLengthRule(int maxLength) implements PaymentScheduleProposalRule {
    @Override
    public List<String> check(PaymentScheduleProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
