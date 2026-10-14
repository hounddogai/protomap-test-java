package com.acme.finance.investor.fund.claim;

import java.util.Map;

public record SegmentFundClaimAdjuster(Map<String, Double> factors) implements FundClaimAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(FundClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
