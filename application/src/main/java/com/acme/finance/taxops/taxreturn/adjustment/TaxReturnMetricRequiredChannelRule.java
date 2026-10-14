package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMetricRequiredChannelRule(String message) implements TaxReturnMetricRule {
    @Override
    public List<String> check(TaxReturnMetric item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
