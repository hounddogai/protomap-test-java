package com.acme.finance.taxops.withholding.proposal;

public record CapWithholdingNoticeAdjuster(double cap) implements WithholdingNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingNotice item, double value) {
        return Math.min(value, cap);
    }
}
