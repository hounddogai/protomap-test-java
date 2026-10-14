package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseQuotaRequiredCodeRule(String message) implements ManualLeaseQuotaRule {
    @Override
    public List<String> check(ManualLeaseQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
