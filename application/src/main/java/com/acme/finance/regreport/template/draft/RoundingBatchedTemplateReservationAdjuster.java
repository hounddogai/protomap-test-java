package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedTemplateReservationAdjuster(double step) implements BatchedTemplateReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedTemplateReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
