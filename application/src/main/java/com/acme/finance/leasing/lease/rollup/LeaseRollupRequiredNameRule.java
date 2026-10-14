package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record LeaseRollupRequiredNameRule(String message) implements LeaseRollupRule {
    @Override
    public List<String> check(LeaseRollup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
