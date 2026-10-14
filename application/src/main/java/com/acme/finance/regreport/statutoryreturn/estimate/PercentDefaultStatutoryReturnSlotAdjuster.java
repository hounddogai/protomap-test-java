package com.acme.finance.regreport.statutoryreturn.estimate;

public record PercentDefaultStatutoryReturnSlotAdjuster(double percent) implements DefaultStatutoryReturnSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultStatutoryReturnSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
