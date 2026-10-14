package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavEstimateRequiredContactEmailRule(String message) implements NavEstimateRule {
    @Override
    public List<String> check(NavEstimate item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
