package com.acme.finance.regreport.filing.template;

public record PercentFilingSegmentAdjuster(double percent) implements FilingSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
