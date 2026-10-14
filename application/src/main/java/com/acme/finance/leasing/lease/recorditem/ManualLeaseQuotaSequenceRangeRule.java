package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseQuotaSequenceRangeRule(int min, int max) implements ManualLeaseQuotaRule {
    @Override
    public List<String> check(ManualLeaseQuota item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
