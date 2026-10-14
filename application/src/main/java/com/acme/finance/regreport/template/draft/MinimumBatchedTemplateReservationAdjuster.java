package com.acme.finance.regreport.template.draft;

public record MinimumBatchedTemplateReservationAdjuster(double minimum) implements BatchedTemplateReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedTemplateReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
