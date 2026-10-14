package com.acme.finance.investor.nav.navdigest;

import java.util.Map;

public record TitlePendingNavExceptionAdjuster(Map<String, Double> factors) implements PendingNavExceptionFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingNavException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
