package com.acme.finance.regreport.attestation.quota;

public record CapCappedAttestationNoticeAdjuster(double cap) implements CappedAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedAttestationNotice item, double value) {
        return Math.min(value, cap);
    }
}
