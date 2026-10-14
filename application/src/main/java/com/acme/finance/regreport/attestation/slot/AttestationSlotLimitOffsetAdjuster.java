package com.acme.finance.regreport.attestation.slot;

public record AttestationSlotLimitOffsetAdjuster(double weight) implements AttestationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(AttestationSlot item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
