package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseRollupRequiredNameRule(String message) implements ManualLeaseRollupRule {
    @Override
    public List<String> check(ManualLeaseRollup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
