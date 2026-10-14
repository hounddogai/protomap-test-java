package com.acme.finance.credit.creditline.quota;

import java.util.Map;

public record ChannelCreditLineTargetAdjuster(Map<String, Double> factors) implements CreditLineTargetStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(CreditLineTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
