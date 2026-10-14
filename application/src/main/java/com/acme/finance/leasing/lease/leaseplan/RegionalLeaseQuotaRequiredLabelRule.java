package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record RegionalLeaseQuotaRequiredLabelRule(String message) implements RegionalLeaseQuotaRule {
    @Override
    public List<String> check(RegionalLeaseQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
