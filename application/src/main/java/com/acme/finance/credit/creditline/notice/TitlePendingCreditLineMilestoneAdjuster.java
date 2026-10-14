package com.acme.finance.credit.creditline.notice;

import java.util.Map;

public record TitlePendingCreditLineMilestoneAdjuster(
        Map<String, Double> factors) implements PendingCreditLineMilestoneModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingCreditLineMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
