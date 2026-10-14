package com.acme.finance.credit.creditline.group;

import java.util.Map;

public record TitleCreditLineQuotaAdjuster(Map<String, Double> factors) implements CreditLineQuotaModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CreditLineQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
