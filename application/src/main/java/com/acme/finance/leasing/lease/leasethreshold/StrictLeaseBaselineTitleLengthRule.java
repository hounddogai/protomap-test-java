package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseBaselineTitleLengthRule(int maxLength) implements StrictLeaseBaselineRule {
    @Override
    public List<String> check(StrictLeaseBaseline item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
