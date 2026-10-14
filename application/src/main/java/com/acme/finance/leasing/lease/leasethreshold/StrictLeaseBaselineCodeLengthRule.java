package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseBaselineCodeLengthRule(int maxLength) implements StrictLeaseBaselineRule {
    @Override
    public List<String> check(StrictLeaseBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
