package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualPaymentScheduleEntryLabelLengthRule(int maxLength) implements ManualPaymentScheduleEntryRule {
    @Override
    public List<String> check(ManualPaymentScheduleEntry item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
