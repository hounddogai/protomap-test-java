package com.acme.finance.regreport.attestation.group;

public record MinimumStrictAttestationNoticeAdjuster(double minimum) implements StrictAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictAttestationNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
