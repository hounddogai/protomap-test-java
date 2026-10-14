package com.acme.finance.regreport.attestation.attestationclaim;

public record PercentRegionalAttestationNoticeAdjuster(double percent) implements RegionalAttestationNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalAttestationNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
