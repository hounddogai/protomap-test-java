package com.acme.finance.investor.fund.summary;

import java.util.Map;

public record TitleFundDigestAdjuster(Map<String, Double> factors) implements FundDigestModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FundDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
