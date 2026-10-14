package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record LeaseQuotaCategoryLengthRule(int maxLength) implements LeaseQuotaRule {
    @Override
    public List<String> check(LeaseQuota item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
