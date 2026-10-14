package com.acme.finance.investor.fund.claim;

import java.util.Map;

public record LabelFundNoticeAdjuster(Map<String, Double> factors) implements FundNoticeStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FundNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
