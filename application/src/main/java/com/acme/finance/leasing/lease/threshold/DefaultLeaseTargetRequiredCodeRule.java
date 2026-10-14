package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseTargetRequiredCodeRule(String message) implements DefaultLeaseTargetRule {
    @Override
    public List<String> check(DefaultLeaseTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
