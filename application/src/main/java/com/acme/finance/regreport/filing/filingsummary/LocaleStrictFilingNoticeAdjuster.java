package com.acme.finance.regreport.filing.filingsummary;

import java.util.Map;

public record LocaleStrictFilingNoticeAdjuster(Map<String, Double> factors) implements StrictFilingNoticeStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(StrictFilingNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
