package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record NavQuotaRequiredLabelRule(String message) implements NavQuotaRule {
    @Override
    public List<String> check(NavQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
