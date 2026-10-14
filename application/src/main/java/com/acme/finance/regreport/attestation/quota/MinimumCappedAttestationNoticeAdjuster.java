package com.acme.finance.regreport.attestation.quota;

public record MinimumCappedAttestationNoticeAdjuster(double minimum) implements CappedAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedAttestationNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
