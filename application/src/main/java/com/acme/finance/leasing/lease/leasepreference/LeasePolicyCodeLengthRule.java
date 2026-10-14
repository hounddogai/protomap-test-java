package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public record LeasePolicyCodeLengthRule(int maxLength) implements LeasePolicyRule {
    @Override
    public List<String> check(LeasePolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
