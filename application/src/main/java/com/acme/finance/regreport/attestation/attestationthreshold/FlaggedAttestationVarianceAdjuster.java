package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAttestationVarianceAdjuster(
        Registry flags,
        String flag,
        double percent) implements AttestationVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AttestationVariance item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
