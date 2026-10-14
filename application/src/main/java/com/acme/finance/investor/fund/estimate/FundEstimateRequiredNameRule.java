package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public record FundEstimateRequiredNameRule(String message) implements FundEstimateRule {
    @Override
    public List<String> check(FundEstimate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
