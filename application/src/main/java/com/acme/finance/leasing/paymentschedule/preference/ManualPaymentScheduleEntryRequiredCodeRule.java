package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualPaymentScheduleEntryRequiredCodeRule(String message) implements ManualPaymentScheduleEntryRule {
    @Override
    public List<String> check(ManualPaymentScheduleEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
