package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseTargetRequiredUnitRule(String message) implements DefaultLeaseTargetRule {
    @Override
    public List<String> check(DefaultLeaseTarget item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
