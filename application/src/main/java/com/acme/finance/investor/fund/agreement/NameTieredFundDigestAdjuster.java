package com.acme.finance.investor.fund.agreement;

import java.util.Map;

public record NameTieredFundDigestAdjuster(Map<String, Double> factors) implements TieredFundDigestAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredFundDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
