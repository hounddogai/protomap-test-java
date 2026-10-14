package com.acme.finance.regreport.statutoryreturn.entry;

public record PercentPrimaryStatutoryReturnBatchAdjuster(
        double percent) implements PrimaryStatutoryReturnBatchModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
