package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseQuotaRequiredCategoryRule(String message) implements ManualLeaseQuotaRule {
    @Override
    public List<String> check(ManualLeaseQuota item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
