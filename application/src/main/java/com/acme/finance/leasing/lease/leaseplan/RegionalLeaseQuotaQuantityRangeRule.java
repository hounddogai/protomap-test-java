package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record RegionalLeaseQuotaQuantityRangeRule(int min, int max) implements RegionalLeaseQuotaRule {
    @Override
    public List<String> check(RegionalLeaseQuota item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
