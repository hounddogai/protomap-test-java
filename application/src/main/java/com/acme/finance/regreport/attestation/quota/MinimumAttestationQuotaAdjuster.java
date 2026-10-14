package com.acme.finance.regreport.attestation.quota;

public record MinimumAttestationQuotaAdjuster(double minimum) implements AttestationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
