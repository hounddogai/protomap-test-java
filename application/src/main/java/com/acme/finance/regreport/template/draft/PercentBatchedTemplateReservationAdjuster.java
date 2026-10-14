package com.acme.finance.regreport.template.draft;

public record PercentBatchedTemplateReservationAdjuster(double percent) implements BatchedTemplateReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedTemplateReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
