package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseRollupCodeLengthRule(int maxLength) implements TieredLeaseRollupRule {
    @Override
    public List<String> check(TieredLeaseRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
