package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseExceptionStartsAtRangeRule(int min, int max) implements ManualLeaseExceptionRule {
    @Override
    public List<String> check(ManualLeaseException item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
