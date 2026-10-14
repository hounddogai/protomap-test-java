package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalAllocationWindowAdjuster(double step) implements GlobalAllocationWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalAllocationWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
