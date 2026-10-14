package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundMetricRequiredCounterpartyRule(String message) implements LegacyFundMetricRule {
    @Override
    public List<String> check(LegacyFundMetric item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
