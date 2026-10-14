package com.acme.finance.revrec.billing.metric;

import java.util.Map;

public record LabelStrictBillingNoticeAdjuster(Map<String, Double> factors) implements StrictBillingNoticeStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictBillingNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
