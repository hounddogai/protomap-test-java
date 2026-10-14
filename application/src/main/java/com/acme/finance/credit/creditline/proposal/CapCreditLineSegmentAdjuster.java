package com.acme.finance.credit.creditline.proposal;

public record CapCreditLineSegmentAdjuster(double cap) implements CreditLineSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineSegment item, double value) {
        return Math.min(value, cap);
    }
}
