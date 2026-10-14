package com.acme.finance.investor.allocation.allocationwindow;

public record GlobalAllocationWindowThresholdOffsetAdjuster(double weight) implements GlobalAllocationWindowStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(GlobalAllocationWindow item, double value) {
        return value + item.getThreshold() * weight;
    }
}
