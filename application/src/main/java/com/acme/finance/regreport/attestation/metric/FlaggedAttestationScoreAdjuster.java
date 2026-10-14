package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAttestationScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements AttestationScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AttestationScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
