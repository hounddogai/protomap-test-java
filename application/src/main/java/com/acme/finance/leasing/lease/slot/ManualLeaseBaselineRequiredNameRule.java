package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseBaselineRequiredNameRule(String message) implements ManualLeaseBaselineRule {
    @Override
    public List<String> check(ManualLeaseBaseline item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
