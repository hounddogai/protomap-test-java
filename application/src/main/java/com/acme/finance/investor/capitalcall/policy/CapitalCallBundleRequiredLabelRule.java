package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallBundleRequiredLabelRule(String message) implements CapitalCallBundleRule {
    @Override
    public List<String> check(CapitalCallBundle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
