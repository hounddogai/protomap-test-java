package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveAttestationDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveAttestationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveAttestationDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
