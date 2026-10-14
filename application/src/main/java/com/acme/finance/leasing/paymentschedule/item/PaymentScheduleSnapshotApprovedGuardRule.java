package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSnapshotApprovedGuardRule(int limit) implements PaymentScheduleSnapshotRule {
    @Override
    public List<String> check(PaymentScheduleSnapshot item) {
        if (item.isApproved() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while approved", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
