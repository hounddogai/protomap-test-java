package com.acme.finance.regreport.filing.template;

public record CapFilingSegmentAdjuster(double cap) implements FilingSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingSegment item, double value) {
        return Math.min(value, cap);
    }
}
