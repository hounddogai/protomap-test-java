package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAccrualDigestQuantityRangeRule(int min, int max) implements ScheduledAccrualDigestRule {
    @Override
    public List<String> check(ScheduledAccrualDigest item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
