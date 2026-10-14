package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseScheduleApprovedGuardRule(double limit) implements GlobalLeaseScheduleRule {
    @Override
    public List<String> check(GlobalLeaseSchedule item) {
        if (item.isApproved() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while approved", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
