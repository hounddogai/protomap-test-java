package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallQuotaRequiredLabelRule(String message) implements CapitalCallQuotaRule {
    @Override
    public List<String> check(CapitalCallQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
