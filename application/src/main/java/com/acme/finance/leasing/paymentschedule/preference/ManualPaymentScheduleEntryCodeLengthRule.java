package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualPaymentScheduleEntryCodeLengthRule(int maxLength) implements ManualPaymentScheduleEntryRule {
    @Override
    public List<String> check(ManualPaymentScheduleEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
