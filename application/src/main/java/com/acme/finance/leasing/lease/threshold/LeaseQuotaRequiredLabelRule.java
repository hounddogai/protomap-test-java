package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record LeaseQuotaRequiredLabelRule(String message) implements LeaseQuotaRule {
    @Override
    public List<String> check(LeaseQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
