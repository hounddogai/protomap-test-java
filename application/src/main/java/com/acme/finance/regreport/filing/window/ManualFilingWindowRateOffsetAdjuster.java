package com.acme.finance.regreport.filing.window;

public record ManualFilingWindowRateOffsetAdjuster(double weight) implements ManualFilingWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ManualFilingWindow item, double value) {
        return value + item.getRate() * weight;
    }
}
