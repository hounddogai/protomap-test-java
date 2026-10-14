package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record DeferralMetricRequiredCodeRule(String message) implements DeferralMetricRule {
    @Override
    public List<String> check(DeferralMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
