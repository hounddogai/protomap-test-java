package com.acme.finance.credit.creditline.audit;

import java.util.Map;

public record TitlePendingCreditLineWindowAdjuster(
        Map<String, Double> factors) implements PendingCreditLineWindowModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingCreditLineWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
