package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSnapshotRequiredUnitRule(String message) implements PaymentScheduleSnapshotRule {
    @Override
    public List<String> check(PaymentScheduleSnapshot item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
