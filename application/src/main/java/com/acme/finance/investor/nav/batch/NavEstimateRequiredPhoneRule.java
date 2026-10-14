package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavEstimateRequiredPhoneRule(String message) implements NavEstimateRule {
    @Override
    public List<String> check(NavEstimate item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
