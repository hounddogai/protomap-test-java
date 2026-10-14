package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AccrualQuotaRequiredRegionRule(String message) implements AccrualQuotaRule {
    @Override
    public List<String> check(AccrualQuota item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
