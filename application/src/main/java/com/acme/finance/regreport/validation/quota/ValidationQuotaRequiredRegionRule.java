package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationQuotaRequiredRegionRule(String message) implements ValidationQuotaRule {
    @Override
    public List<String> check(ValidationQuota item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
