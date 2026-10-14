package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementQuotaRequiredCategoryRule(String message) implements RemeasurementQuotaRule {
    @Override
    public List<String> check(RemeasurementQuota item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
