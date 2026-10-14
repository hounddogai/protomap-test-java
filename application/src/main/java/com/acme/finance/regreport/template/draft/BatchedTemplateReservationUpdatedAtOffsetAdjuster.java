package com.acme.finance.regreport.template.draft;

public record BatchedTemplateReservationUpdatedAtOffsetAdjuster(
        double weight) implements BatchedTemplateReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(BatchedTemplateReservation item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
