package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RegionalPaymentScheduleProposalCodeLengthRule(
        int maxLength) implements RegionalPaymentScheduleProposalRule {
    @Override
    public List<String> check(RegionalPaymentScheduleProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
