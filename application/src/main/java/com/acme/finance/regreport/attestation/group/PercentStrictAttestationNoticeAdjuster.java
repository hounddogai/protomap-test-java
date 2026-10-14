package com.acme.finance.regreport.attestation.group;

public record PercentStrictAttestationNoticeAdjuster(double percent) implements StrictAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictAttestationNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
