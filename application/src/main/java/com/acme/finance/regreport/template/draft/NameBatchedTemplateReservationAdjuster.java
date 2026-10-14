package com.acme.finance.regreport.template.draft;

import java.util.Map;

public record NameBatchedTemplateReservationAdjuster(
        Map<String, Double> factors) implements BatchedTemplateReservationAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedTemplateReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
