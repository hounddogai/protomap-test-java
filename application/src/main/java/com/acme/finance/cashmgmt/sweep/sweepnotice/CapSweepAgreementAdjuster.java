package com.acme.finance.cashmgmt.sweep.sweepnotice;

public record CapSweepAgreementAdjuster(double cap) implements SweepAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepAgreement item, double value) {
        return Math.min(value, cap);
    }
}
