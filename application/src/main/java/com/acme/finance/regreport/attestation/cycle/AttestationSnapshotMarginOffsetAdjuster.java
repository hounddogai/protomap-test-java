package com.acme.finance.regreport.attestation.cycle;

public record AttestationSnapshotMarginOffsetAdjuster(double weight) implements AttestationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(AttestationSnapshot item, double value) {
        return value + item.getMargin() * weight;
    }
}
