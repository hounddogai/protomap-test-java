package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseTargetUnitLengthRule(int maxLength) implements DefaultLeaseTargetRule {
    @Override
    public List<String> check(DefaultLeaseTarget item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
