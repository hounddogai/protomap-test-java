package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseQuotaCategoryLengthRule(int maxLength) implements ManualLeaseQuotaRule {
    @Override
    public List<String> check(ManualLeaseQuota item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
