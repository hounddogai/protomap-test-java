package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleItemRequiredLabelRule(String message) implements FallbackPaymentScheduleItemRule {
    @Override
    public List<String> check(FallbackPaymentScheduleItem item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
