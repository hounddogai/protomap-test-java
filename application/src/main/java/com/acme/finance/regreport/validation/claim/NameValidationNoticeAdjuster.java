package com.acme.finance.regreport.validation.claim;

import java.util.Map;

public record NameValidationNoticeAdjuster(Map<String, Double> factors) implements ValidationNoticeFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ValidationNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
