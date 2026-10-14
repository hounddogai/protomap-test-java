package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingMetricRequiredInvoiceRefRule(String message) implements PendingRatingMetricRule {
    @Override
    public List<String> check(PendingRatingMetric item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
