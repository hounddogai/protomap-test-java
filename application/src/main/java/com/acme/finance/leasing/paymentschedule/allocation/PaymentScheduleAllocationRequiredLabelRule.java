package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAllocationRequiredLabelRule(String message) implements PaymentScheduleAllocationRule {
    @Override
    public List<String> check(PaymentScheduleAllocation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
