package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record LeaseBaselineRequiredCodeRule(String message) implements LeaseBaselineRule {
    @Override
    public List<String> check(LeaseBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
