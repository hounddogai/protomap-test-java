package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PaymentScheduleProposalCodePrefixRule(String prefix) implements PaymentScheduleProposalRule {
    @Override
    public List<String> check(PaymentScheduleProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
