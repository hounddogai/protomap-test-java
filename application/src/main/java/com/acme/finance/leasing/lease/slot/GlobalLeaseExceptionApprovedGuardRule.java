package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseExceptionApprovedGuardRule(double limit) implements GlobalLeaseExceptionRule {
    @Override
    public List<String> check(GlobalLeaseException item) {
        if (item.isApproved() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while approved", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
