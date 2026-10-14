package com.acme.finance.leasing.rightofuse.metric;

public record CapRightOfUseAgreementAdjuster(double cap) implements RightOfUseAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RightOfUseAgreement item, double value) {
        return Math.min(value, cap);
    }
}
