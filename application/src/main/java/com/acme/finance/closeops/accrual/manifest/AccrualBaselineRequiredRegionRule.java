package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record AccrualBaselineRequiredRegionRule(String message) implements AccrualBaselineRule {
    @Override
    public List<String> check(AccrualBaseline item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
