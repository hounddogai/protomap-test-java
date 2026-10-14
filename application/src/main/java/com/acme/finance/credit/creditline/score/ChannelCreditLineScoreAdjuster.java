package com.acme.finance.credit.creditline.score;

import java.util.Map;

public record ChannelCreditLineScoreAdjuster(Map<String, Double> factors) implements CreditLineScoreAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(CreditLineScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
