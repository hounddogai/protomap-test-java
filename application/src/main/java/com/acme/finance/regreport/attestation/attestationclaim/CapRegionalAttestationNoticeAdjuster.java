package com.acme.finance.regreport.attestation.attestationclaim;

public record CapRegionalAttestationNoticeAdjuster(double cap) implements RegionalAttestationNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAttestationNotice item, double value) {
        return Math.min(value, cap);
    }
}
