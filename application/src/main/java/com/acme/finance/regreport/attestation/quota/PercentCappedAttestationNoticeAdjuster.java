package com.acme.finance.regreport.attestation.quota;

public record PercentCappedAttestationNoticeAdjuster(double percent) implements CappedAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedAttestationNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
