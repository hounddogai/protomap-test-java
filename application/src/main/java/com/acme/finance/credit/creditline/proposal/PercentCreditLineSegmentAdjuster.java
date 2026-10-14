package com.acme.finance.credit.creditline.proposal;

public record PercentCreditLineSegmentAdjuster(double percent) implements CreditLineSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
