package com.acme.finance.revrec.schedule.schedulebatch;

public record LegacyScheduleManifestBookingDateOffsetAdjuster(double weight) implements LegacyScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(LegacyScheduleManifest item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
